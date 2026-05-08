package br.com.wswork.cars;

import br.com.wswork.cars.model.Carro;
import br.com.wswork.cars.model.Marca;
import br.com.wswork.cars.model.Modelo;
import br.com.wswork.cars.repository.CarroRepository;
import br.com.wswork.cars.repository.MarcaRepository;
import br.com.wswork.cars.repository.ModeloRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CarroControllerIntegrationTest {

    @Autowired MockMvc mockMvc;
    @Autowired CarroRepository carroRepo;
    @Autowired ModeloRepository modeloRepo;
    @Autowired MarcaRepository marcaRepo;

    private Modelo modelo;

    @BeforeEach
    void setUp() {
        carroRepo.deleteAll();
        modeloRepo.deleteAll();
        marcaRepo.deleteAll();

        Marca marca = marcaRepo.save(Marca.builder().nomeMarca("TestMarca").build());
        modelo = modeloRepo.save(Modelo.builder()
                .marca(marca).nome("TestModelo").valorFipe(BigDecimal.valueOf(50000)).build());
    }

    @Test
    void GET_api_cars_retornaFormatoCompativel() throws Exception {
        carroRepo.save(Carro.builder()
                .modelo(modelo).timestampCadastro(1696539488L)
                .ano(2022).combustivel("FLEX").numPortas(4).cor("PRATA").build());

        mockMvc.perform(get("/api/cars"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cars", hasSize(1)))
                .andExpect(jsonPath("$.cars[0].nomeModelo").value("TestModelo"))
                .andExpect(jsonPath("$.cars[0].brand").value(modelo.getMarca().getId()));
    }

    @Test
    void POST_api_carros_criaCarroERetorna201() throws Exception {
        String body = """
                {
                  "modeloId": %d,
                  "ano": 2023,
                  "combustivel": "flex",
                  "numPortas": 4,
                  "cor": "azul"
                }
                """.formatted(modelo.getId());

        mockMvc.perform(post("/api/carros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.combustivel").value("FLEX"))
                .andExpect(jsonPath("$.cor").value("AZUL"));
    }

    @Test
    void POST_api_carros_retorna422_camposInvalidos() throws Exception {
        mockMvc.perform(post("/api/carros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void DELETE_api_carros_retorna204() throws Exception {
        Carro carro = carroRepo.save(Carro.builder()
                .modelo(modelo).timestampCadastro(1696539488L)
                .ano(2020).combustivel("GASOLINA").numPortas(4).cor("PRETA").build());

        mockMvc.perform(delete("/api/carros/" + carro.getId()))
                .andExpect(status().isNoContent());
    }

    @Test
    void GET_api_carros_id_retorna404_seNaoExiste() throws Exception {
        mockMvc.perform(get("/api/carros/99999"))
                .andExpect(status().isNotFound());
    }
}
