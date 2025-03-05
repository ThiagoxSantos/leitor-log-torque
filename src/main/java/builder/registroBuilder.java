package builder;

import java.text.Normalizer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

import org.apache.log4j.Logger;

import model.Registro;

public class registroBuilder {
	
		private Registro registro;

		private static Logger logger = Logger.getLogger(registroBuilder.class);

//		private String formatarValoresInteiros(String valor) {
//			try {
//				logger.debug("Formatando string para long, para retirar zeros");
//				logger.debug("Valor atual da string: "+valor);
//				if (valor == null || valor.equalsIgnoreCase("")) {
//					return "";
//				}
//				valor = valor.replace("+", "");
//				valor = valor.replace("-", "");
//				Long num = Long.parseLong(valor);
//
//				valor = String.valueOf(num);
//
//				logger.debug("Valor formatado: "+num);
//				return valor;
//			} catch (Exception e) {
//				logger.warn("N�o foi poss�vel formatar para long. Detalhes: "+e);
//				return valor;
//			}
//		}
		
		private int formatarInteiro(String valor) {
			try {
				logger.debug("Formatando RPM para remocao das casas decimais");
				logger.debug("Valor atual da string: "+valor);

				if (valor.isEmpty()) {
					return 999;
				}
				int value = Math.round(Float.parseFloat(valor.trim()));

				logger.debug("Valor formatado: "+value);
				return value;
			} catch (Exception e) {
				logger.warn("Nao foi possivel formatar RPM para remocao das casas decimais. Detalhes: "+e);
				return 999;
			}
		}

		private String formatarString(String valor) {
			try {
				logger.debug("Formatando string para retirar caracteres especiais");
				logger.debug("Valor atual da string: "+valor);

				if (valor.isEmpty()) {
					return "";
				}
				valor = valor.replace("+", "").trim();
				valor = Normalizer.normalize(valor, Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]", "");

				logger.debug("Valor formatado: "+valor);
				return valor;
			} catch (Exception e) {
				logger.warn("Nao foi possivel formatar a string para retirar caracteres especiais. Detalhes: "+e);
				return valor;
			}
		}

		private LocalDateTime formatarData(String dataCSV) {
			try {
				logger.debug("Formatando data para o pattern dd/MM/yyyy HH:mm:ss");

				if (!dataCSV.trim().equals("")) {

					dataCSV = validaFormatoData(dataCSV);
					
					logger.debug("LocalDateTime antes de formatar: " + dataCSV);
					
					DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss");
					
					LocalDateTime dataFormatada = LocalDateTime.parse(dataCSV, formatter);

					logger.debug("Data formatada: " + dataFormatada);
					
					return dataFormatada;

				} else {
					logger.debug("Data esta vazia, nao foi possivel formatar: " + dataCSV);
					return null;
				}
			} catch (Exception e) {
				logger.error(e);
				
				logger.warn("Erro ao formatar data. Retornando valor 00/00/0000 00:00:00");
				
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
				
				LocalDateTime dataFormatada = LocalDateTime.parse("00/00/0000 00:00:00", formatter);
				
				return dataFormatada;
			}
		}
		
		public String validaFormatoData(String data) {
			
			if (data.contains(".")) {
				data = data.replace(".", "");
			}
			
			return data.substring(0, 20);
		}

		public Registro formatRowValuesRegistro(String[] columns, String[] columnTitles) {
			try {
				registro = new Registro();
				for (int i = 0; i < columns.length; i++) {
					logger.debug("Setando apenas campos necessarios para o objeto Registro");

					String value = formatarString(columns[i]);
					String titleValue = columnTitles[i];

					logger.debug("Titulo do Arquivo: "+titleValue);
					logger.debug(" Valor referente ao titulo: "+value);

					if (titleValue.equalsIgnoreCase("Device Time")) {
						registro.setDataDispositivo(formatarData(value));
					} else if (titleValue.equalsIgnoreCase("Ethanol Fuel %(%)")) {
						registro.setEtanolCombustivel(Float.parseFloat(value));
					} else if (titleValue.equalsIgnoreCase("Fuel Level (From Engine ECU)(%)")) {
						registro.setNivelCombustivel(Float.parseFloat(value));
					} else if (titleValue.equalsIgnoreCase("Throttle Position(Manifold)(%)")) {
						registro.setPosicaoBorboleta(Float.parseFloat(value));
					} else if (titleValue.equalsIgnoreCase("Engine RPM(rpm)")) {
						registro.setRpmMotor(formatarInteiro(value));
					} else if (titleValue.equalsIgnoreCase("Ambient air temp(Â°C)")) {
						registro.setTempAmbiente(Float.parseFloat(value));
					} else if (titleValue.equalsIgnoreCase("Intake Air Temperature(Â°C)")) {
						registro.setTempIntake(Float.parseFloat(value));
					} else if (titleValue.equalsIgnoreCase("Engine Coolant Temperature(Â°C)")) {
						registro.setTempLiqRadiador(Float.parseFloat(value));
					} else if (titleValue.equalsIgnoreCase("Turbo Boost & Vacuum Gauge(bar)")) {
						registro.setPressaoTurbo(Float.parseFloat(value));
					} else if (titleValue.equalsIgnoreCase("Speed (OBD)(km/h)")) {
						registro.setVelocidade(Integer.parseInt(value));
					} else if (titleValue.equalsIgnoreCase("Voltage (OBD Adapter)(V)")) {
						registro.setVoltagem(Float.parseFloat(value));
					} else if (titleValue.equalsIgnoreCase("Catalyst Temperature (Bank 1 Sensor 1)(Â°C)")) {
						registro.setTempCatalisador(Float.parseFloat(value));
					} else if (titleValue.equalsIgnoreCase("Horsepower (At the wheels)(hp)")) {
						registro.setCvNaRoda(value.equals("-") ? 0 : Float.parseFloat(value));
					}
				}
				
				return registro;
				
			} catch (Exception d) {
				logger.error("Erro ao setar campos do objeto Registro. Detalhes: "+d);
			}
			return null;
		}
	

}
