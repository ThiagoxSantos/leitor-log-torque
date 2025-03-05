package model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "registro")
public class Registro {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idRegistro;
	
	@Column(name="dataDispositivo")
	private LocalDateTime dataDispositivo;
	
	@Column(name="etanolCombustivel")
	private float etanolCombustivel;
	
	@Column(name="nivelCombustivel")
	private float nivelCombustivel;
	
	@Column(name="posicaoBorboleta")
	private float posicaoBorboleta;
	
	@Column(name="rpmMotor")
	private int rpmMotor;
	
	@Column(name="tempAmbiente")
	private float tempAmbiente;
	
	@Column(name="tempIntake")
	private float tempIntake;
	
	@Column(name="tempLiqRadiador")
	private float tempLiqRadiador;
	
	@Column(name="pressaoTurbo")
	private float pressaoTurbo;
	
	@Column(name="velocidade")
	private int velocidade;
	
	@Column(name="voltagem")
	private float voltagem;
	
	@Column(name="cvNaRoda")
	private float cvNaRoda;
	
	@Column(name="tempCatalisador")
	private float tempCatalisador;

	public Registro() {

	}
	
	public String toString() {
		return " Data do registro: " + dataDispositivo + " Velocidade: " + velocidade
				+ " RPM: " + rpmMotor + " Temperatura radiador: " + tempLiqRadiador
				+ " Temperatura intake: " + tempIntake+ " Temperatura ambiente: " + tempAmbiente
				+ " Pressao turbo: " + pressaoTurbo + " TPS: " + posicaoBorboleta
				+ " % Etanol: " + etanolCombustivel + " Nivel tanque: " + nivelCombustivel
				+ " Bateria: " + voltagem + " Cavalos na roda: " + cvNaRoda 
				+ " Temperatura do catalisador: " + tempCatalisador + "\n";
	}

	public long getIdRegistro() {
		return idRegistro;
	}

	public void setIdRegistro(long idRegistro) {
		this.idRegistro = idRegistro;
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

	public float getCvNaRoda() {
		return cvNaRoda;
	}

	public void setCvNaRoda(float cvNaRoda) {
		this.cvNaRoda = cvNaRoda;
	}

	public float getTempCatalisador() {
		return tempCatalisador;
	}

	public void setTempCatalisador(float tempCatalisador) {
		this.tempCatalisador = tempCatalisador;
	}
}
