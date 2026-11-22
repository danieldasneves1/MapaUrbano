package v1.mapaurbano.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GeoItem(
        List<GeoapiResultado> results
) {}
