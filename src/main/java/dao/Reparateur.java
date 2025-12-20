package dao;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Reparateur {
	@Id
	protected String cin;
	protected String nom;
	protected String prenom;
	protected String login;
	protected String mdp;
	protected double pourcentage;
	protected double caisse;
	@Column(length = 10)
	protected String num_tel;
	@ManyToOne
	protected Magasin magasin;
	@OneToMany(mappedBy = "reparateur",fetch = FetchType.LAZY)
	protected List<Reparation> reparations;
}
