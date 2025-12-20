package dao;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Magasin {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String patente;
	@Column(length = 20)
	private String nom;
	@Column(length = 50)
	private String adresse;
	@OneToMany(mappedBy = "magasin",fetch = FetchType.LAZY)
	private List<Reparateur> reparateurs;
	@ManyToOne
	private Proprietaire proprietaire;
}
