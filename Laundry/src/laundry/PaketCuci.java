/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundry;

/**
 *
 * @author admin
 */
public abstract class PaketCuci {
    protected String namaPaket;
    protected double hargaDasar;
    
    public PaketCuci(String namaPaket,double hargaDasar)
            throws DataPaketTidakValidException{
        if(hargaDasar<=0)throw new DataPaketTidakValidException("Harga Dasar Harus Lebih dari 0");
        this.namaPaket=namaPaket;
        this.hargaDasar=hargaDasar;
    }
    public String getNamaPaket(){
        return namaPaket;
    }
    public abstract double hitungTotalBiaya();
}
