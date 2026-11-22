package v1.mapaurbano.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import v1.mapaurbano.dto.request.OcorrenciaRequestDTO;
import v1.mapaurbano.dto.response.GeoItem;
import v1.mapaurbano.dto.response.GeoapiResponseDTO;
import v1.mapaurbano.dto.response.GeoapiResultado;
import v1.mapaurbano.exception.GeocodificacaoException;
import v1.mapaurbano.exception.GlobalExceptionHandler;

@Service
@RequiredArgsConstructor
public class GeoapiService {

    private final WebClient webClient;

    @Value("${geoapi.keyapi}")
    private String keyApi;

    public GeoapiResponseDTO buscarCoordenadas(String logradouro, String numero, String bairro, String cidade){
        String endCompleto = String.join(", " , logradouro, numero, bairro, cidade, "Brasil");

        GeoItem response = webClient.get().uri(
                uriBuilder -> uriBuilder
                        .path("/search")
                        .queryParam("text", endCompleto)
                        .queryParam("apiKey", keyApi)
                        .queryParam("format", "json")
                        .queryParam("limit", 1)
                        .build())
                .retrieve()
                .bodyToMono(GeoItem.class)
                .block();

        if(response == null || response.results() == null|| response.results().isEmpty()){
            throw new GeocodificacaoException("Coordenadas nao encontradas");
        }

        GeoapiResultado resultado = response.results().get(0);

        GeoapiResponseDTO geoapiResponseDTO = new GeoapiResponseDTO(resultado.lon(), resultado.lat());

        return geoapiResponseDTO;
    }


}
