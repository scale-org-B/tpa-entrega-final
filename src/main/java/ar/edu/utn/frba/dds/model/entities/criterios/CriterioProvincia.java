package ar.edu.utn.frba.dds.model.entities.criterios;

import ar.edu.utn.frba.dds.model.entities.Hecho;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;

@Entity
@DiscriminatorValue("PROVINCIA")
public class CriterioProvincia extends Criterio {
  @Column
  private String provincia;

  public CriterioProvincia(String provincia) {
    this.provincia = provincia;
  }

  public CriterioProvincia() {
  }

  @Override
  public boolean aplicarFiltro(Hecho hecho) {
    if (hecho.getProvinciaAsignada() == null) return false;

    return hecho.getProvinciaAsignada()
        .equalsIgnoreCase(provincia);
  }

}
