package v1.mapaurbano.dto.response;

import java.math.BigDecimal;

public record GeoapiResponseDTO (

        BigDecimal longitude,
        BigDecimal latitude

){}
