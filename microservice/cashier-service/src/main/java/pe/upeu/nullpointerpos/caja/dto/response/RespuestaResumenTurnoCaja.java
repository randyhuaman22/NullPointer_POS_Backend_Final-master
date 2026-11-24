package pe.upeu.nullpointerpos.caja.dto.response;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

public record RespuestaResumenTurnoCaja(
        Long idTurno,
        Long idCajero,
        String codigoCajero,
        String estado,
        BigDecimal montoInicial,
        OffsetDateTime fechaApertura,
        OffsetDateTime fechaCierre,
        int cantidadPagos,
        BigDecimal totalVentas,
        BigDecimal totalEfectivo,
        BigDecimal totalYape,
        BigDecimal totalPlin,
        BigDecimal totalTarjeta,
        BigDecimal totalDigital,
        BigDecimal efectivoEsperadoEnCaja,
        BigDecimal montoReal,
        BigDecimal diferencia,
        List<RespuestaPagoTurno> pagos
) {}
