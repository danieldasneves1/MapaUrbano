package v1.mapaurbano.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GeoapiResultado(
        BigDecimal lat,
        BigDecimal lon

) {}
