package com.exemplo.demorest.model;

import java.sql.Date;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



@Entity
public class Contato {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String Responsavel;
	private String Tarefa;
	private Date Data;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getResponsavel() {
		return Responsavel;
	}
	public void setResponsavel(String Responsavel) {
		this.Responsavel = Responsavel;
	}
	public String getTarefa() {
		return Tarefa;
	}
	public void setTarefa(String Tarefa) {
		this.Tarefa = Tarefa;
	}
	public Date getData() {
		return Data;
	}
	public void setData(Date Data) {
		this.Data = Data;
	}
	@Override
	public String toString() {
		return "Contato [id=" + id + ", Responsavel=" + Responsavel + ", Tarefa=" + Tarefa + ", Data=" + Data + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(Tarefa, Data, id, Responsavel);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Contato other = (Contato) obj;
		return Objects.equals(Tarefa, other.Tarefa) && Objects.equals(Data, other.Data) && Objects.equals(id, other.id)
				&& Objects.equals(Responsavel, other.Responsavel);
	}
	
	
}
