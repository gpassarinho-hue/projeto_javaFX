import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        // Dropdown box com as impressoras
        Impressora3D ender3 = new Impressora3D("Ender 3", 1500, 350, "ender3.jpg", "Impressora FDM, ideal para iniciantes e entusiastas");
        Impressora3D k1 = new Impressora3D("Creality K1", 3500, 500, "k1.jpg", "Impressora 3D de alta velocidade, ideal para profissionais e iniciantes");
        Impressora3D bambu = new Impressora3D("Bambu Lab A1", 4200, 400, "bambu_a1.jpg", "Impressora FDM, ideal para profissionais");

        ComboBox<Impressora3D> comboImpressora = new ComboBox<>();
        comboImpressora.getItems().addAll(ender3, k1, bambu);

        ImageView imagemImpressora = new ImageView();
        Label labelPreco = new Label();
        Label labelPotencia = new Label();
        Label labelDescricao = new Label();

        comboImpressora.setOnAction(e -> {
            Impressora3D selecionada = comboImpressora.getValue();
            labelPreco.setText("Preço: R$ " + selecionada.getPreco());
            labelPotencia.setText("Potência: " + selecionada.getPotenciaWatts() + " W");
            labelDescricao.setText(selecionada.getDescricao());
            Image imagem = new Image("file:src/resources/images/" + selecionada.getImagemPath());
            imagemImpressora.setFitWidth(200);
            imagemImpressora.setFitHeight(200);
            imagemImpressora.setPreserveRatio(true);
            imagemImpressora.setImage(imagem);
        });

        VBox infoBox = new VBox(labelPreco, labelPotencia, labelDescricao);
        VBox secao1 = new VBox(comboImpressora, imagemImpressora, infoBox);
    
        // Seção 2 - Dados do Projeto
        Label labelArquivo = new Label("Arquivo do modelo:");
        TextField txtArquivo = new TextField();

        Label labelDescricaoProjeto = new Label("Descrição do objeto:");
        TextArea txtDescricao = new TextArea();

        Label labelPeso = new Label("Peso do modelo (g):");
        TextField txtPeso = new TextField();

        Label labelSuporte = new Label("Peso de suporte / desperdício (g):");
        TextField txtSuporte = new TextField();

        Label labelMaterial = new Label("Material:");
        ComboBox<String> comboMaterial = new ComboBox<>();
        comboMaterial.getItems().addAll("PLA");

        Label labelDensidade = new Label("Densidade / Qualidade:");
        ComboBox<MaterialImpressao> comboDensidade = new ComboBox<>();

        MaterialImpressao plaLow = new MaterialImpressao("Baixa (0,08 R$/g)", 0.08);
        MaterialImpressao plaMed = new MaterialImpressao("Média (0,12 R$/g)", 0.12);
        MaterialImpressao plaHigh = new MaterialImpressao("Alta (0,18 R$/g)", 0.18);
        comboDensidade.getItems().addAll(plaLow, plaMed, plaHigh);

        Label labelTempo = new Label("Tempo de impressão (estimado):");
        TextField txtTempo = new TextField();

        Label labelPreparo = new Label("Tempo de preparo / acabamento:");
        TextField txtPreparo = new TextField();

        Label labelTaxaFalha = new Label("Taxa de falha (%):");
        TextField txtTaxaFalha = new TextField();

        Label labelQuantidadePecas = new Label("Quantidade de peças:");
        TextField txtQuantidadePecas = new TextField();

        Label labelTarifa = new Label("Tarifa de energia:");
        RadioButton rbDiurna = new RadioButton("Diurna (R$ 0,95 / kWh)");
        RadioButton rbNoturna = new RadioButton("Noturna (R$ 0,65 / kWh)");
        ToggleGroup toggleTarifa = new ToggleGroup();
        rbDiurna.setToggleGroup(toggleTarifa);
        rbNoturna.setToggleGroup(toggleTarifa);
        rbDiurna.setSelected(true);

        Label labelMaoObra = new Label("Valor da mão de obra:");
        TextField txtMaoObra = new TextField();

        Label labelMargem = new Label("Margem de lucro desejada:");
        TextField txtMargem = new TextField();

        Button btnCalcular = new Button("Calcular Custos");

        GridPane secao2 = new GridPane();
        secao2.setHgap(10); // espaço horizontal entre colunas
        secao2.setVgap(8);  // espaço vertical entre linhas

        // linha 0 - arquivo e descrição ocupam largura total
        secao2.add(labelArquivo, 0, 0);
        secao2.add(txtArquivo, 0, 1, 3, 1); 
        secao2.add(labelDescricaoProjeto, 0, 2);
        secao2.add(txtDescricao, 0, 3, 3, 1); 

        // linha 4 - Material, densidade, peso com os Combos
        secao2.add(labelMaterial, 0, 4);
        secao2.add(labelDensidade, 1, 4);
        secao2.add(labelPeso, 2, 4);
        secao2.add(comboMaterial, 0, 5);
        secao2.add(comboDensidade, 1, 5);
        secao2.add(txtPeso, 2, 5);

        // linha 6 - Suporte, taxa falha, quantidade de peças
        secao2.add(labelSuporte, 0, 6);
        secao2.add(labelTaxaFalha, 1, 6);
        secao2.add(labelQuantidadePecas, 2, 6);

        secao2.add(txtSuporte, 0, 7);
        secao2.add(txtTaxaFalha, 1, 7);
        secao2.add(txtQuantidadePecas, 2, 7);

        // linha 8 - Tempos
        secao2.add(labelTempo, 0, 8);
        secao2.add(labelPreparo, 1, 8);

        secao2.add(txtTempo, 0, 9);
        secao2.add(txtPreparo, 1, 9);

        // linha 10 - Tarifa e Mão de Obra
        secao2.add(labelTarifa, 0, 10);
        secao2.add(labelMaoObra, 1, 10);

        secao2.add(rbDiurna, 0, 11);
        secao2.add(rbNoturna, 0, 12);
        secao2.add(txtMaoObra, 1, 11);

        // linha 13 - Margem de lucro
        secao2.add(labelMargem, 0, 13);
        secao2.add(txtMargem, 0, 14);

        // linha 15 - Botões
        secao2.add(btnCalcular, 0, 15, 2, 1);

        Label lblCustoMaterial = new Label();
        Label lblCustoMaquina = new Label();
        Label lblCustoEnergia = new Label();
        Label lblCustoMaoObra = new Label();
        Label lblCustoManutencao = new Label();
        Label lblCustoTotal = new Label();
        Label lblValorVenda = new Label();

        GridPane direito = new GridPane();
        direito.setHgap(20);
        direito.setVgap(10);
        direito.setPadding(new Insets(20));

        // cabeçalho
        Label cabItem = new Label("Item");
        Label cabDetalhe = new Label("Detalhamento");
        Label cabCusto = new Label("Custo (R$)");
        cabItem.setStyle("-fx-font-weight: bold;");
        cabDetalhe.setStyle("-fx-font-weight: bold;");
        cabCusto.setStyle("-fx-font-weight: bold;");

        direito.add(new Label("Custo Total"), 0, 6);
        direito.add(new Label("Valor de Venda"), 0, 7);
        direito.add(cabItem, 0, 0);
        direito.add(cabDetalhe, 1, 0);
        direito.add(cabCusto, 2, 0);

        // linhas de resultado
        direito.add(new Label("Material"), 0, 1);
        direito.add(new Label("Máquina"), 0, 2);
        direito.add(new Label("Energia"), 0, 3);
        direito.add(new Label("Manutenção"), 0, 4);
        direito.add(new Label("Mão de Obra"), 0, 5);

        direito.add(lblCustoMaterial, 2, 1);
        direito.add(lblCustoMaquina, 2, 2);
        direito.add(lblCustoEnergia, 2, 3);
        direito.add(lblCustoManutencao, 2, 4);
        direito.add(lblCustoMaoObra, 2, 5);
        direito.add(lblCustoTotal, 2, 6);
        direito.add(lblValorVenda, 2, 7);
        direito.getStyleClass().add("painel-resultado");

        // Botão de calcular

        btnCalcular.setOnAction(e -> {
            double pesoModelo = Double.parseDouble(txtPeso.getText());
            double pesoSuporte = Double.parseDouble(txtSuporte.getText());
            int quantidadePecas = Integer.parseInt(txtQuantidadePecas.getText());
            double tempoImpressao = Double.parseDouble(txtTempo.getText());
            double tempoPreparo = Double.parseDouble(txtPreparo.getText());
            double taxaFalha = Double.parseDouble(txtTaxaFalha.getText());
            double valorMaoObra = Double.parseDouble(txtMaoObra.getText());
            double margemLucro = Double.parseDouble(txtMargem.getText());

            MaterialImpressao materialSelecionado = comboDensidade.getValue();

            ProjetoImpressao projeto = new ProjetoImpressao(
                materialSelecionado,
                txtArquivo.getText(),
                txtDescricao.getText(),
                pesoModelo,
                pesoSuporte,
                quantidadePecas,
                tempoImpressao,
                tempoPreparo,
                taxaFalha,
                valorMaoObra,
                margemLucro
            );

            CalculadoraCusto calc = new CalculadoraCusto();
            Impressora3D impressoraSelecionada = comboImpressora.getValue();
            double valorKwh = rbDiurna.isSelected() ? 0.95 : 0.65;
            double custoTotal = calc.calcularCustoTotal(projeto, impressoraSelecionada, 8, valorKwh);
            lblCustoMaterial.setText("R$ " + String.format("%.2f", calc.calcularCustoMaterial(projeto)));
            lblCustoMaquina.setText("R$ " + String.format("%.2f", calc.calcularCustoMaquina(impressoraSelecionada, projeto, 8)));
            lblCustoEnergia.setText("R$ " + String.format("%.2f", calc.calcularCustoEnergia(impressoraSelecionada, projeto, valorKwh)));
            lblCustoManutencao.setText("R$ " + String.format("%.2f", 0.50 * projeto.getTempoImpressao()));
            lblCustoMaoObra.setText("R$ " + String.format("%.2f", calc.calcularCustoMaoDeObra(projeto)));
            lblCustoTotal.setText("R$ " + String.format("%.2f", custoTotal));
            lblValorVenda.setText("R$ " + String.format("%.2f", custoTotal * (1 + margemLucro / 100)));
        });
        lblCustoTotal.getStyleClass().add("custo-total");
        lblValorVenda.getStyleClass().add("valor-venda");
        
        // lado esquerdo terá seção 1 + seção 2 + botões
        VBox esquerdo = new VBox(secao1, secao2);

        ScrollPane scrollEsquerdo = new ScrollPane(esquerdo);
        scrollEsquerdo.setFitToWidth(true);

        HBox raiz = new HBox(scrollEsquerdo, direito);
        Scene scene = new Scene(raiz, 1200, 800);
        scene.getStylesheets().add("file:src/resources/style.css");
        stage.setTitle("Calculadora de Custos - Impressão 3D");
        stage.setScene(scene);
        stage.show(); 
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}