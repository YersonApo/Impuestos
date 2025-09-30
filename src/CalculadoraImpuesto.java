public class CalculadoraImpuesto {

    public static class Resultado {
        private double valorInicial;
        private double despuesProntoPago;
        private double despuesServicioPublico;
        private double despuesTraslado;
        private double totalDescuentos;
        private double impuestoFinal;

        public double getValorInicial() { return valorInicial; }
        public double getDespuesProntoPago() { return despuesProntoPago; }
        public double getDespuesServicioPublico() { return despuesServicioPublico; }
        public double getDespuesTraslado() { return despuesTraslado; }
        public double getTotalDescuentos() { return totalDescuentos; }
        public double getImpuestoFinal() { return impuestoFinal; }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("Valor comercial inicial: $%,.2f\\n", valorInicial));
            sb.append(String.format("Después pronto pago: $%,.2f\\n", despuesProntoPago));
            sb.append(String.format("Después servicio público: $%,.2f\\n", despuesServicioPublico));
            sb.append(String.format("Después traslado de cuenta: $%,.2f\\n", despuesTraslado));
            sb.append(String.format("Total descuentos aplicados: $%,.2f\\n", totalDescuentos));
            sb.append(String.format("Impuesto a pagar (valor restante): $%,.2f\\n", impuestoFinal));
            return sb.toString();
        }
    }

    public static Resultado calcular(double valorComercial,
                                     boolean aplicaProntoPago, double prontoPagoPct,
                                     boolean aplicaServicioPublico, double servicioPublicoValor,
                                     boolean aplicaTraslado, double trasladoPct) {

        if (aplicaTraslado && aplicaProntoPago && trasladoPct <= prontoPagoPct) {
            throw new IllegalArgumentException("El porcentaje de traslado debe ser mayor que el de pronto pago.");
        }

        Resultado r = new Resultado();
        r.valorInicial = valorComercial;
        double actual = valorComercial;

        if (aplicaProntoPago) {
            double descuento = actual * (prontoPagoPct / 100.0);
            actual -= descuento;
            r.despuesProntoPago = actual;
        } else {
            r.despuesProntoPago = actual;
        }

        if (aplicaServicioPublico) {
            double descuento = servicioPublicoValor;
            actual -= descuento;
            if (actual < 0) actual = 0;
            r.despuesServicioPublico = actual;
        } else {
            r.despuesServicioPublico = actual;
        }

        if (aplicaTraslado) {
            double descuento = actual * (trasladoPct / 100.0);
            actual -= descuento;
            r.despuesTraslado = actual;
        } else {
            r.despuesTraslado = actual;
        }

        r.impuestoFinal = actual;
        r.totalDescuentos = r.valorInicial - r.impuestoFinal;
        return r;
    }
}
