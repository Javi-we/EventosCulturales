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
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author ASUS VIVOBOOK PRO
 */
@Entity
@Table(name = "presentacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Presentacion.findAll", query = "SELECT p FROM Presentacion p"),
    @NamedQuery(name = "Presentacion.findByIdPresentacion", query = "SELECT p FROM Presentacion p WHERE p.idPresentacion = :idPresentacion"),
    @NamedQuery(name = "Presentacion.findByHoraInicio", query = "SELECT p FROM Presentacion p WHERE p.horaInicio = :horaInicio"),
    @NamedQuery(name = "Presentacion.findByHoraFin", query = "SELECT p FROM Presentacion p WHERE p.horaFin = :horaFin"),
    @NamedQuery(name = "Presentacion.findByEscenario", query = "SELECT p FROM Presentacion p WHERE p.escenario = :escenario"),
    @NamedQuery(name = "Presentacion.findByCachet", query = "SELECT p FROM Presentacion p WHERE p.cachet = :cachet")})
public class Presentacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_presentacion")
    private Integer idPresentacion;
    @Column(name = "hora_inicio")
    @Temporal(TemporalType.TIME)
    private Date horaInicio;
    @Column(name = "hora_fin")
    @Temporal(TemporalType.TIME)
    private Date horaFin;
    @Size(max = 50)
    @Column(name = "escenario")
    private String escenario;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "cachet")
    private BigDecimal cachet;
    @OneToMany(mappedBy = "idPresentacion")
    private Collection<Requerimientotecnico> requerimientotecnicoCollection;
    @JoinColumn(name = "id_evento", referencedColumnName = "id_evento")
    @ManyToOne
    private Evento idEvento;
    @JoinColumn(name = "id_artista", referencedColumnName = "id_usuario")
    @ManyToOne
    private Usuario idArtista;

    public Presentacion() {
    }

    public Presentacion(Integer idPresentacion) {
        this.idPresentacion = idPresentacion;
    }

    public Integer getIdPresentacion() {
        return idPresentacion;
    }

    public void setIdPresentacion(Integer idPresentacion) {
        this.idPresentacion = idPresentacion;
    }

    public Date getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Date horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Date getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Date horaFin) {
        this.horaFin = horaFin;
    }

    public String getEscenario() {
        return escenario;
    }

    public void setEscenario(String escenario) {
        this.escenario = escenario;
    }

    public BigDecimal getCachet() {
        return cachet;
    }

    public void setCachet(BigDecimal cachet) {
        this.cachet = cachet;
    }

    @XmlTransient
    public Collection<Requerimientotecnico> getRequerimientotecnicoCollection() {
        return requerimientotecnicoCollection;
    }

    public void setRequerimientotecnicoCollection(Collection<Requerimientotecnico> requerimientotecnicoCollection) {
        this.requerimientotecnicoCollection = requerimientotecnicoCollection;
    }

    public Evento getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(Evento idEvento) {
        this.idEvento = idEvento;
    }

    public Usuario getIdArtista() {
        return idArtista;
    }

    public void setIdArtista(Usuario idArtista) {
        this.idArtista = idArtista;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPresentacion != null ? idPresentacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Presentacion)) {
            return false;
        }
        Presentacion other = (Presentacion) object;
        if ((this.idPresentacion == null && other.idPresentacion != null) || (this.idPresentacion != null && !this.idPresentacion.equals(other.idPresentacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "eventos.Presentacion[ idPresentacion=" + idPresentacion + " ]";
    }
    
}
