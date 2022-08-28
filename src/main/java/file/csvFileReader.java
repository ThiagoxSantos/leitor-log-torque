package file;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import builder.registroBuilder;
import model.Registro;

public class csvFileReader {

	private static Logger logger = Logger.getLogger(csvFileReader.class);

	private final String FILE_PATH_TRIB = "utils/files/trackLog*.csv";
	private final String FILE_PATH = "utils/files";

	private final String FILE_KEY_OSTUP = "OSTUP";
	private final String FILE_KEY_ATRIB = "ATRIB";

	// private HashMap<String, String> filePathMap;

	private List<Registro> registroList;

	private String[] columnTitles;

	public csvFileReader() {
		this.registroList = new ArrayList<Registro>();
//        this.filePathMap = new HashMap<>();

//        this.filePathMap.put(FILE_KEY_OSTUP, FILE_PATH_OSTUP);
//        this.filePathMap.put(FILE_KEY_ATRIB, FILE_PATH_TRIB);
	}

	public List<Registro> getRegistrosCSV() {
		try {

			File file = new File(FILE_PATH);

			for (String arq : file.list()) {
				
				if (arq.endsWith(".csv")) {
					lerArquivo(FILE_PATH + "/" + arq);
					
					logger.info("Arquivo " + FILE_PATH + "/" + arq + " lido!");
				}
			}

			return registroList;
		} catch (Exception e) {
			logger.error("Erro ao ler os arquivos (CSV). Detalhes: " + e);
		}

		return null;
	}

	private void lerArquivo(String pathArq) {
		BufferedReader bufferedReader = null;
		String row = "";

		logger.info("Iniciando processo para ler o arquivo CSV");

		logger.info("Lendo o arquivo: " + pathArq);

		boolean isFirstLoop = true;
		int cont = 0;

		try {
			bufferedReader = new BufferedReader(new FileReader(pathArq));
			while ((row = bufferedReader.readLine()) != null) {
				row = row.replaceAll(",", ", ");
				logger.debug("Leu a linha do arquivo e substituiu ',' por ', '");

				String[] columns;
				try {
					String csvDivisor = ",";
					logger.debug("Tentou separar todas as colunas com ','");
					columns = row.split(csvDivisor);
					logger.debug("Colunas splitadas");
				} catch (Exception ex) {
					try {
						String csvDivisor = ",";
						logger.debug("Tentou separar todas as colunas com ','");
						columns = row.split(csvDivisor);
						logger.debug("Colunas splitadas");
					} catch (Exception ec) {
						logger.error("Nao foi possivel realizar o split nas colunas. Detalhes: " + ec);
						return;
					}
				}

				if (isFirstLoop) {
					logger.debug("Coletando a primeira linha do arquivo (titulos), para construir o objeto Registro");
					fillRowTitles(columns);
				} else {
					logger.debug("Coletando todas as linhas do arquivo (exceto titulos), para construir o objeto Registro");

					Registro registro = new registroBuilder().formatRowValuesRegistro(columns, columnTitles);
					if (registro != null) {
						registroList.add(registro);
						cont++;
						logger.info("registro buildado e adicionado na lista");
					}

				}
				isFirstLoop = false;
			}
			logger.info("Todos os objetos de registro foram adicionados na lista. Processo encerrado");
			logger.info("Foram lidos " + cont + " registros no arquivo " + pathArq);
		} catch (IOException e) {
			logger.error("Erro ao ler o arquivo CSV. Detalhes: " + e);
		} finally {
			if (bufferedReader != null) {
				try {
					bufferedReader.close();
				} catch (IOException e) {
					logger.warn("Erro de arquivo. Detalhes: " + e);
				}
			}
		}

	}

	private void fillRowTitles(String[] columns) {
		try {
			columnTitles = new String[columns.length];
			logger.debug("Linha de titulos coletadas: " + columnTitles);
			for (int i = 0; i < columns.length; i++) {
				logger.info("Preenchendo o titulo em uma variavel global.");
				columnTitles[i] = columns[i].trim();
				logger.debug("Coluna de titulo (global) preenchida: " + columnTitles[i]);
			}
			logger.info("Todas as colunas de titulo foram lidas, processo encerrado");
		} catch (Exception e) {
			logger.error("Erro ao preencher campos (titulos) do CSV. Detalhes: " + e);
		}
	}
}