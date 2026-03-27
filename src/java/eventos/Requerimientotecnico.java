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

/**
 *
 * @author ASUS VIVOBOOK PRO
 */
@Entity
@Table(name = "requerimientotecnico")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Requerimientotecnico.findAll", query = "SELECT r FROM Requerimientotecnico r"),
    @NamedQuery(name = "Requerimientotecnico.findByIdReq", query = "SELECT r FROM Requerimientotecnico r WHERE r.idReq = :idReq"),
    @NamedQuery(name = "Requerimientotecnico.findByTipo", query = "SELECT r FROM Requerimientotecnico r WHERE r.tipo = :tipo"),
    @NamedQuery(name = "Requerimientotecnico.findByEstado", query = "SELECT r FROM Requerimientotecnico r WHERE r.estado = :estado")})
public class Requerimientotecnico implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_req")
    private Integer idReq;
    @Size(max = 50)
    @Column(name = "tipo")
    private String tipo;
    @Lob
    @Size(max = 65535)
    @Column(name = "descripcion")
    private String descripcion;
    @Size(max = 20)
    @Column(name = "estado")
    private String estado;
    @JoinColumn(name = "id_presentacion", referencedColumnName = "id_presentacion")
    @ManyToOne
    private Presentacion idPresentacion;

    public Requerimientotecnico() {
    }

    public Requerimientotecnico(Integer idReq) {
        this.idReq = idReq;
    }

    public Integer getIdReq() {
        return idReq;
    }

    public void setIdReq(Integer idReq) {
        this.idReq = idReq;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Presentacion getIdPresentacion() {
        return idPresentacion;
    }

    public void setIdPresentacion(Presentacion idPresentacion) {
        this.idPresentacion = idPresentacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idReq != null ? idReq.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Requerimientotecnico)) {
            return false;
        }
        Requerimientotecnico other = (Requerimientotecnico) object;
        if ((this.idReq == null && other.idReq != null) || (this.idReq != null && !this.idReq.equals(other.idReq))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "eventos.Requerimientotecnico[ idReq=" + idReq + " ]";
    }
    
}
