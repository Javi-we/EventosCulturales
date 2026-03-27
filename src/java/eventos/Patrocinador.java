/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventos;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author ASUS VIVOBOOK PRO
 */
@Entity
@Table(name = "patrocinador")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Patrocinador.findAll", query = "SELECT p FROM Patrocinador p"),
    @NamedQuery(name = "Patrocinador.findByIdPatrocinador", query = "SELECT p FROM Patrocinador p WHERE p.idPatrocinador = :idPatrocinador"),
    @NamedQuery(name = "Patrocinador.findByNombreEmpresa", query = "SELECT p FROM Patrocinador p WHERE p.nombreEmpresa = :nombreEmpresa"),
    @NamedQuery(name = "Patrocinador.findByContacto", query = "SELECT p FROM Patrocinador p WHERE p.contacto = :contacto")})
public class Patrocinador implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_patrocinador")
    private Integer idPatrocinador;
    @Size(max = 100)
    @Column(name = "nombre_empresa")
    private String nombreEmpresa;
    @Size(max = 100)
    @Column(name = "contacto")
    private String contacto;
    @OneToMany(mappedBy = "idPatrocinador")
    private Collection<Patrocinio> patrocinioCollection;

    public Patrocinador() {
    }

    public Patrocinador(Integer idPatrocinador) {
        this.idPatrocinador = idPatrocinador;
    }

    public Integer getIdPatrocinador() {
        return idPatrocinador;
    }

    public void setIdPatrocinador(Integer idPatrocinador) {
        this.idPatrocinador = idPatrocinador;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    @XmlTransient
    public Collection<Patrocinio> getPatrocinioCollection() {
        return patrocinioCollection;
    }

    public void setPatrocinioCollection(Collection<Patrocinio> patrocinioCollection) {
        this.patrocinioCollection = patrocinioCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPatrocinador != null ? idPatrocinador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Patrocinador)) {
            return false;
        }
        Patrocinador other = (Patrocinador) object;
        if ((this.idPatrocinador == null && other.idPatrocinador != null) || (this.idPatrocinador != null && !this.idPatrocinador.equals(other.idPatrocinador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "eventos.Patrocinador[ idPatrocinador=" + idPatrocinador + " ]";
    }
    
}
