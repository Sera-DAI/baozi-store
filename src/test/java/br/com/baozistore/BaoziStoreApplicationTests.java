package br.com.baozistore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:testdb")
@AutoConfigureMockMvc
class BaoziStoreApplicationTests {

    @Autowired
    MockMvc mvc;

    @Test
    void fluxoCompletoDeCrud() throws Exception {
        mvc.perform(post("/clientes").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Teste\",\"clienteDesde\":\"2026-01-10\"}"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.id").value(1));
        mvc.perform(post("/produtos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Baozi\",\"preco\":6.50,\"estoque\":true}"))
                .andExpect(status().isCreated());
        mvc.perform(post("/pedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"clienteId\":1,\"produtoId\":1,\"quantidade\":3}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cliente.nome").value("Teste"))
                .andExpect(jsonPath("$.quantidade").value(3));

        mvc.perform(get("/pedidos")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
        mvc.perform(get("/clientes/1")).andExpect(status().isOk());
        mvc.perform(get("/produtos/99")).andExpect(status().isNotFound());

        // cliente com pedido vinculado nao pode ser apagado
        mvc.perform(delete("/clientes/1")).andExpect(status().isConflict());
        mvc.perform(delete("/pedidos/1")).andExpect(status().isNoContent());
        mvc.perform(delete("/clientes/1")).andExpect(status().isNoContent());
        mvc.perform(get("/clientes/1")).andExpect(status().isNotFound());
    }
}
