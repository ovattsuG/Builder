package iot;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Criando Nó Básico ---");
        try {
            // Criação de um nó básico com apenas os campos obrigatórios
            SensorNode noBasico = new SensorNode.SensorNodeBuilder()
                    .comIdentificador("NODE_001")
                    .comSensor("Temperatura DS18B20")
                    .build();
            
            System.out.println(noBasico);
        } catch (IllegalStateException e) {
            System.err.println("Erro ao criar Nó Básico: " + e.getMessage());
        }

        System.out.println("\n--- Criando Nó Avançado ---");
        try {
            // Criação de um nó avançado sobreescrevendo os valores padrão
            SensorNode noAvancado = new SensorNode.SensorNodeBuilder()
                    .comIdentificador("NODE_LORA_002")
                    .comSensor("Qualidade do Ar MQ-135")
                    .comProtocolo("LoRaWAN")
                    .comIntervalo(5000)
                    .comDisplay(true)
                    .comBateria("18650 3000mAh")
                    .build();
            
            System.out.println(noAvancado);
        } catch (IllegalStateException e) {
            System.err.println("Erro ao criar Nó Avançado: " + e.getMessage());
        }
        
        System.out.println("\n--- Testando Validação (Erro Esperado) ---");
        try {
            // Tentando criar um nó omitindo um campo obrigatório
            SensorNode noInvalido = new SensorNode.SensorNodeBuilder()
                    .comSensor("Umidade DHT22")
                    .build(); // Faltando o identificador
                    
            System.out.println(noInvalido);
        } catch (IllegalStateException e) {
            System.err.println("Validação funcionou perfeitamente: " + e.getMessage());
        }
    }
}
