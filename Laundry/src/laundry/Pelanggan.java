/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package laundry;

/**
 *
 * @author admin
 */
public class Pelanggan {
    private String idPelanggan;
    private String namaPelanggan;
    private String noPelanggan;
    
    private static int counter=1;
    public Pelanggan(String namaPelanggan,String noPelanggan){
        this.namaPelanggan=namaPelanggan;
        this.noPelanggan=noPelanggan;
        this.idPelanggan=String.format("P%03d", counter);
        counter++;
        
    }
    
    public String getNama(){
        return namaPelanggan;
    }
    public String getNomor(){
        return noPelanggan;
    }
    public String getId(){
        return idPelanggan;
    }
}
