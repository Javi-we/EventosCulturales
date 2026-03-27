/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventos;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author ASUS VIVOBOOK PRO
 */
@Entity
@Table(name = "patrocinio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Patrocinio.findAll", query = "SELECT p FROM Patrocinio p"),
    @NamedQuery(name = "Patrocinio.findByIdPatrocinio", query = "SELECT p FROM Patrocinio p WHERE p.idPatrocinio = :idPatrocinio"),
    @NamedQuery(name = "Patrocinio.findByMonto", query = "SELECT p FROM Patrocinio p WHERE p.monto = :monto")})
public class Patrocinio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_patrocinio")
    private Integer idPatrocinio;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "monto")
    private BigDecimal monto;
    @Lob
    @Size(max = 65535)
    @Column(name = "beneficios")
    private String beneficios;
    @JoinColumn(name = "id_evento", referencedColumnName = "id_evento")
    @ManyToOne
    private Evento idEvento;
    @JoinColumn(name = "id_patrocinador", referencedColumnName = "id_patrocinador")
    @ManyToOne
    private Patrocinador idPatrocinador;

    public Patrocinio() {
    }

    public Patrocinio(Integer idPatrocinio) {
        this.idPatrocinio = idPatrocinio;
    }

    public Integer getIdPatrocinio() {
        return idPatrocinio;
    }

    public void setIdPatrocinio(Integer idPatrocinio) {
        this.idPatrocinio = idPatrocinio;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(String beneficios) {
        this.beneficios = beneficios;
    }

    public Evento getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(Evento idEvento) {
        this.idEvento = idEvento;
    }

    public Patrocinador getIdPatrocinador() {
        return idPatrocinador;
    }

    public void setIdPatrocinador(Patrocinador idPatrocinador) {
        this.idPatrocinador = idPatrocinador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPatrocinio != null ? idPatrocinio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Patrocinio)) {
            return false;
        }
        Patrocinio other = (Patrocinio) object;
        if ((this.idPatrocinio == null && other.idPatrocinio != null) || (this.idPatrocinio != null && !this.idPatrocinio.equals(other.idPatrocinio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "eventos.Patrocinio[ idPatrocinio=" + idPatrocinio + " ]";
    }
    
}
