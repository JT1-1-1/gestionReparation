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
public class Appareil {
	@Id
	private int imei;
	@Column(length = 10)
	private String marque;
	@Column(length = 25)
	private String model;
	@OneToMany(mappedBy = "appareil",fetch = FetchType.LAZY)
	private List<Reparation> reparations;
}
