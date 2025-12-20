package dao;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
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
public class Client {
	@Id
	private String cin;
	@Column(length = 20)
	private String nom;
	@Column(length = 20)
	private String prenom;
	@Column(length = 150)
	private String adresse;
	@Column(length = 10)
	private String num_tel;
	@OneToMany(mappedBy = "client",fetch = FetchType.LAZY)
	private List<Reparation> reparations;
}
