package dao;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.FetchType;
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
public class Proprietaire extends Reparateur{
	@OneToMany(mappedBy = "proprietaire",fetch = FetchType.LAZY)
	private List<Magasin> magasins;
}
