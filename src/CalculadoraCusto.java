public class CalculadoraCusto {
    public double calcularCustoMaterial(ProjetoImpressao projeto){ // Custo do material
        double custo_Material = projeto.getPesoModelo() * projeto.getMaterial().getCustoGrama(); 
        return custo_Material;
    }
    public double calcularCustoMaquina(Impressora3D impressora, ProjetoImpressao projeto, double horasPorDia){ // Custo da máquina
        double horas_totais = 2 * 365 * horasPorDia;
        double custo_maquina_horas = impressora.getPreco() / horas_totais;
        double custo_maquina = custo_maquina_horas * projeto.getTempoImpressao();

        return custo_maquina;
    }
    public double calcularCustoEnergia(Impressora3D impressora, ProjetoImpressao projeto, double valor_kwh){ // Custo da Energia
        double energia_kwh = (impressora.getPotenciaWatts() / 1000 ) * projeto.getTempoImpressao();
        double custo_energia = energia_kwh * valor_kwh;

        return custo_energia;
    }
    public double calcularCustoMaoDeObra(ProjetoImpressao projeto){ // Custo da Mão de Obra
        double tempo_trabalho = projeto.getTempoImpressao() + projeto.getTempoPreparo();
        double custo_MaoDeObra = tempo_trabalho * projeto.getValorMaoObra();

        return custo_MaoDeObra;
    }
    public double calcularCustoTotal(ProjetoImpressao projeto, Impressora3D impressora, double horasPorDia, double valor_kwh){ // Custo total
        double material = calcularCustoMaterial(projeto);
        double maquina = calcularCustoMaquina(impressora, projeto, horasPorDia);
        double energia = calcularCustoEnergia(impressora, projeto, valor_kwh);
        double maoDeObra = calcularCustoMaoDeObra(projeto);
        double manutencao = 0.50 * projeto.getTempoImpressao();
        double custo_total = material + maquina + energia + maoDeObra + manutencao;

        return custo_total;
    }
}
