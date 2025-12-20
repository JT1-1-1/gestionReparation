package dao;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Reparation {
	@Id
	private int imei;
	@Column(length = 150)
	private String cause;
	@Column(length = 20)
	private String etat;
	private double avance;
	private String codeReparation;
	@ManyToOne
	private Reparateur reparateur;
	@ManyToOne
	private Client client;
	@ManyToOne
	private Appareil appareil;
}
