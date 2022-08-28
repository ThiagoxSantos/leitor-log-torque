package model;

import java.time.LocalDateTime;

public class Registro {

	private LocalDateTime dataDispositivo;
	private float etanolCombustivel;
	private float nivelCombustivel;
	private float posicaoBorboleta;
	private int rpmMotor;
	private float tempAmbiente;
	private float tempIntake;
	private float tempLiqRadiador;
	private float pressaoTurbo;
	private int velocidade;
	private float voltagem;

	public Registro() {

	}
	
	public String toString() {
		return "Data do registro: " + dataDispositivo + "\n" + "Velocidade: " + velocidade
				+ "\n" + "RPM: " + rpmMotor + "\n" + "Temperatura radiador: " + tempLiqRadiador
				+ "\n" + "Temperatura intake: " + tempIntake + "\n" + "Temperatura ambiente: " + tempAmbiente
				+ "\n" + "Pressao turbo: " + pressaoTurbo + "\n" + "TPS: " + posicaoBorboleta
				+ "\n" + "% Etanol: " + etanolCombustivel + "\n" + "Nivel tanque: " + nivelCombustivel
				+ "\n" + "Bateria: " + voltagem;
	}

	public LocalDateTime getDataDispositivo() {
		return dataDispositivo;
	}

	public void setDataDispositivo(LocalDateTime dataDispositivo) {
		this.dataDispositivo = dataDispositivo;
	}

	public float getEtanolCombustivel() {
		return etanolCombustivel;
	}

	public void setEtanolCombustivel(float etanolCombustivel) {
		this.etanolCombustivel = etanolCombustivel;
	}

	public float getNivelCombustivel() {
		return nivelCombustivel;
	}

	public void setNivelCombustivel(float nivelCombustivel) {
		this.nivelCombustivel = nivelCombustivel;
	}

	public float getPosicaoBorboleta() {
		return posicaoBorboleta;
	}

	public void setPosicaoBorboleta(float posicaoBorboleta) {
		this.posicaoBorboleta = posicaoBorboleta;
	}

	public int getRpmMotor() {
		return rpmMotor;
	}

	public void setRpmMotor(int rpmMotor) {
		this.rpmMotor = rpmMotor;
	}

	public float getTempAmbiente() {
		return tempAmbiente;
	}

	public void setTempAmbiente(float tempAmbiente) {
		this.tempAmbiente = tempAmbiente;
	}

	public float getTempIntake() {
		return tempIntake;
	}

	public void setTempIntake(float tempIntake) {
		this.tempIntake = tempIntake;
	}

	public float getTempLiqRadiador() {
		return tempLiqRadiador;
	}

	public void setTempLiqRadiador(float tempLiqRadiador) {
		this.tempLiqRadiador = tempLiqRadiador;
	}

	public float getPressaoTurbo() {
		return pressaoTurbo;
	}

	public void setPressaoTurbo(float pressaoTurbo) {
		this.pressaoTurbo = pressaoTurbo;
	}

	public int getVelocidade() {
		return velocidade;
	}

	public void setVelocidade(int velocidade) {
		this.velocidade = velocidade;
	}

	public float getVoltagem() {
		return voltagem;
	}

	public void setVoltagem(float voltagem) {
		this.voltagem = voltagem;
	}
}
