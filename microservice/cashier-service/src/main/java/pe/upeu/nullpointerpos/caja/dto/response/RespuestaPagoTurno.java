package pe.upeu.nullpointerpos.caja.dto.response;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record RespuestaPagoTurno(
        Long idPago,
        Long idPedido,
        String metodo,
        BigDecimal importe,
        BigDecimal importeRecibido,
        BigDecimal vuelto,
        String numeroOperacion,
        String ultimosDigitos,
        String estado,
        OffsetDateTime fechaCreacion
) {}
