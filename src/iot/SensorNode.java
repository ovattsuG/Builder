package iot;

public class SensorNode {

    // Atributos privados garantindo o encapsulamento
    private final String identificador;
    private final String tipoSensor;
    private final String protocoloComunicacao;
    private final int intervaloLeitura;
    private final boolean possuiDisplay;
    private final String tipoBateria;

    // Construtor privado para forçar o uso do Builder
    private SensorNode(SensorNodeBuilder builder) {
        this.identificador = builder.identificador;
        this.tipoSensor = builder.tipoSensor;
        this.protocoloComunicacao = builder.protocoloComunicacao;
        this.intervaloLeitura = builder.intervaloLeitura;
        this.possuiDisplay = builder.possuiDisplay;
        this.tipoBateria = builder.tipoBateria;
    }

    // Apenas getters para garantir imutabilidade
    public String getIdentificador() {
        return identificador;
    }

    public String getTipoSensor() {
        return tipoSensor;
    }

    public String getProtocoloComunicacao() {
        return protocoloComunicacao;
    }

    public int getIntervaloLeitura() {
        return intervaloLeitura;
    }

    public boolean isPossuiDisplay() {
        return possuiDisplay;
    }

    public String getTipoBateria() {
        return tipoBateria;
    }

    @Override
    public String toString() {
        return "SensorNode {" +
                "\n  identificador='" + identificador + '\'' +
                ",\n  tipoSensor='" + tipoSensor + '\'' +
                ",\n  protocoloComunicacao='" + protocoloComunicacao + '\'' +
                ",\n  intervaloLeitura=" + intervaloLeitura + " ms" +
                ",\n  possuiDisplay=" + possuiDisplay +
                ",\n  tipoBateria='" + tipoBateria + '\'' +
                "\n}";
    }

    // Static Inner Class Builder
    public static class SensorNodeBuilder {
        private String identificador;
        private String tipoSensor;
        // Valores padrão definidos aqui
        private String protocoloComunicacao = "Wi-Fi";
        private int intervaloLeitura = 1000;
        private boolean possuiDisplay = false;
        private String tipoBateria = "Li-Po 1000mAh";

        // Métodos fluentes
        public SensorNodeBuilder comIdentificador(String identificador) {
            this.identificador = identificador;
            return this;
        }

        public SensorNodeBuilder comSensor(String tipoSensor) {
            this.tipoSensor = tipoSensor;
            return this;
        }

        public SensorNodeBuilder comProtocolo(String protocoloComunicacao) {
            this.protocoloComunicacao = protocoloComunicacao;
            return this;
        }

        public SensorNodeBuilder comIntervalo(int intervaloLeitura) {
            this.intervaloLeitura = intervaloLeitura;
            return this;
        }

        public SensorNodeBuilder comDisplay(boolean possuiDisplay) {
            this.possuiDisplay = possuiDisplay;
            return this;
        }

        public SensorNodeBuilder comBateria(String tipoBateria) {
            this.tipoBateria = tipoBateria;
            return this;
        }

        // Método build com validação
        public SensorNode build() {
            if (this.identificador == null || this.identificador.trim().isEmpty()) {
                throw new IllegalStateException("O campo obrigatório 'identificador' não foi preenchido.");
            }
            if (this.tipoSensor == null || this.tipoSensor.trim().isEmpty()) {
                throw new IllegalStateException("O campo obrigatório 'tipoSensor' não foi preenchido.");
            }
            return new SensorNode(this);
        }
    }
}
