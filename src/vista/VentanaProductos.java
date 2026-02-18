
package vista;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;
import modelo.ColaCliente;
import modelo.Excepcion;
import modelo.ListaProducto;
import modelo.Producto;


public class VentanaProductos extends javax.swing.JFrame {

       FondoPanel fondo = new FondoPanel();
       ColaCliente datosClientes;
       ListaProducto factura = new ListaProducto();
       public static ListaProducto enVenta=new ListaProducto();
       DefaultTableModel modelo; 
       //Creacion de productos
       static Producto frapuccino= new Producto("Frapuccino", 5000,5);
       static Producto cafe = new Producto("Cafe", 3000,14);
       static Producto cruasan = new Producto("Cruasán", 3000,23);
       static Producto tamal = new Producto("Combo Tamal", 8000,25);
       static Producto tinto = new Producto("Tinto", 1000,60);
       static Producto costilla = new Producto("Combo Caldo de Costilla",12000,10);
       

    public VentanaProductos(ColaCliente datosClientes,ListaProducto enVenta) {
        this.setContentPane(fondo);
        initComponents();
        this.datosClientes=datosClientes;
        this.enVenta=enVenta;
        txt_vendido_frapu.setVisible(false);
        txt_vendido_caffe.setVisible(false);
        txt_vendido_cruasan.setVisible(false);
        txt_vendido_tamal.setVisible(false);
        txt_vendido_tinto.setVisible(false);
        txt_vendido_caldo.setVisible(false);
        
        
        modelo = new DefaultTableModel();
        
        modelo.addColumn("Descripción");
        modelo.addColumn("cantidad");
        modelo.addColumn("Precio total");
        this.table_factura.setModel(modelo);
        btn_restar_frapu.setEnabled(false);
        btx_recibo.setEnabled(false);
        btx_salir.setVisible(false);
        btx_salir.setEnabled(false);
        
        datosClientes.imprimir();
        
        txt_usuario.setText("Bienvenido Usuario: "+datosClientes.getCabeza().getCliente().getNombre());
        this.setLocationRelativeTo(null);
        
        btn_restar_frapu.setEnabled(false);
        btn_restar_caldo.setEnabled(false);
        btn_restar_cafe.setEnabled(false);
        btn_restar_tamal.setEnabled(false);
        btn_restar_tinto.setEnabled(false);
        btn_restar_cruasan.setEnabled(false);
        
        btn_agregar_frapu.setEnabled(false);
        btn_agregar_cafe.setEnabled(false);
        btn_agregar_caldo.setEnabled(false);
        btn_agregar_cruasan.setEnabled(false);
        btn_agregar_tamal.setEnabled(false);
        btn_agregar_tinto.setEnabled(false);
        
        //Agregacion de cantidad
        
        txt_cantidad_frapuccino.setText(String.valueOf(frapuccino.getCantidad()));
        txt_cantidad_cafe.setText(String.valueOf(cafe.getCantidad()));
        txt_cantidad_cruasan.setText(String.valueOf(cruasan.getCantidad()));
        txt_cantidad_tamal.setText(String.valueOf(tamal.getCantidad()));
        txt_cantidad_tinto.setText(String.valueOf(tinto.getCantidad()));
        txt_cantidad_costilla.setText(String.valueOf(costilla.getCantidad()));
        
        //Agregacion de precios
        
        txt_precio_frapuccino.setText(String.valueOf(frapuccino.getPrecio()));
        txt_precio_cafe.setText(String.valueOf(cafe.getPrecio()));
        txt_precio_cruasan.setText(String.valueOf(cruasan.getPrecio()));
        txt_precio_tamal.setText(String.valueOf(tamal.getPrecio()));
        txt_precio_tinto.setText(String.valueOf(tinto.getPrecio()));
        txt_precio_caldo.setText(String.valueOf(costilla.getPrecio()));
        //agregacion de productos en la lista
        
        enVenta.insertar(frapuccino);
        enVenta.insertar(cafe);
        enVenta.insertar(cruasan);
        enVenta.insertar(tamal);
        enVenta.insertar(tinto);
        enVenta.insertar(costilla);
        
        System.out.println(enVenta.getCabeza().getProducto().getCantidad());
 
        comprobarVentaTotal(txt_cantidad_frapuccino, txt_vendido_frapu);
        comprobarVentaTotal(txt_cantidad_cafe, txt_vendido_caffe);
        comprobarVentaTotal(txt_cantidad_cruasan, txt_vendido_cruasan);
        comprobarVentaTotal(txt_cantidad_tamal, txt_vendido_tamal);
        comprobarVentaTotal(txt_cantidad_tinto, txt_vendido_tinto);
        comprobarVentaTotal(txt_cantidad_costilla, txt_vendido_caldo);
        
        if (comprobarVentaTotal(txt_cantidad_frapuccino, txt_vendido_frapu)==true
                &&comprobarVentaTotal(txt_cantidad_cafe, txt_vendido_caffe)==true
                &&comprobarVentaTotal(txt_cantidad_cruasan, txt_vendido_cruasan)==true
                &&comprobarVentaTotal(txt_cantidad_tamal, txt_vendido_tamal)==true
                &&comprobarVentaTotal(txt_cantidad_tinto, txt_vendido_tinto)==true
                &&comprobarVentaTotal(txt_cantidad_costilla, txt_vendido_caldo)==true) {
            btx_salir.setEnabled(true);
            btx_salir.setVisible(true);
            JOptionPane.showMessageDialog(null, "Ya se han vendido todos los Productos que teníamos disponibles, por favor abandone la aplicación", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
        
    }

    private VentanaProductos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new FondoPanel();
        txt_vendido_caldo = new javax.swing.JLabel();
        btx_regresar = new javax.swing.JButton();
        btx_recibo = new javax.swing.JButton();
        btx_total = new javax.swing.JButton();
        txt_precio_caldo = new javax.swing.JLabel();
        txt_nombre_caldoCostilla = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        txt_precio_tinto = new javax.swing.JLabel();
        txt_nombre_tinto = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        txt_precio_tamal = new javax.swing.JLabel();
        txt_nombre_comboTamal = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        txt_precio_cafe = new javax.swing.JLabel();
        txt_nombre_cafe = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        txt_precio_cruasan = new javax.swing.JLabel();
        txt_nombre_crusan = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        txt_precio_frapuccino = new javax.swing.JLabel();
        txt_nombre_frapuccino = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txt_usuario = new javax.swing.JLabel();
        txt_cantidad_frapuccino = new javax.swing.JLabel();
        txt_cantidad_cafe = new javax.swing.JLabel();
        txt_cantidad_cruasan = new javax.swing.JLabel();
        txt_cantidad_tamal = new javax.swing.JLabel();
        txt_cantidad_tinto = new javax.swing.JLabel();
        txt_cantidad_costilla = new javax.swing.JLabel();
        btn_aumentar_cafe = new javax.swing.JButton();
        btn_aumentar_frapu = new javax.swing.JButton();
        btn_restar_cafe = new javax.swing.JButton();
        btn_restar_frapu = new javax.swing.JButton();
        btn_aumentar_cruasan = new javax.swing.JButton();
        btn_restar_cruasan = new javax.swing.JButton();
        btn_restar_tamal = new javax.swing.JButton();
        btn_aumentar_tamal = new javax.swing.JButton();
        btn_restar_tinto = new javax.swing.JButton();
        btn_aumentar_tinto = new javax.swing.JButton();
        btn_aumentar_caldo = new javax.swing.JButton();
        btn_restar_caldo = new javax.swing.JButton();
        btn_agregar_frapu = new javax.swing.JButton();
        btn_agregar_cafe = new javax.swing.JButton();
        btn_agregar_cruasan = new javax.swing.JButton();
        btn_agregar_tamal = new javax.swing.JButton();
        btn_agregar_tinto = new javax.swing.JButton();
        btn_agregar_caldo = new javax.swing.JButton();
        txt_cant_agre_cafe = new javax.swing.JLabel();
        txt_cant_agre_frapu = new javax.swing.JLabel();
        txt_cant_agre_cruasan = new javax.swing.JLabel();
        txt_cant_agre_tamal = new javax.swing.JLabel();
        txt_cant_agre_tinto = new javax.swing.JLabel();
        txt_cant_agre_costilla = new javax.swing.JLabel();
        txt_vendido_frapu = new javax.swing.JLabel();
        txt_vendido_caffe = new javax.swing.JLabel();
        txt_vendido_cruasan = new javax.swing.JLabel();
        txt_vendido_tamal = new javax.swing.JLabel();
        txt_vendido_tinto = new javax.swing.JLabel();
        btx_salir = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        txt_iva = new javax.swing.JTextField();
        txt_total = new javax.swing.JTextField();
        txt_sub_total = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        table_factura = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Vanilla Coffe: Productos");

        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_vendido_caldo.setBackground(new java.awt.Color(255, 255, 255));
        txt_vendido_caldo.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        txt_vendido_caldo.setForeground(new java.awt.Color(255, 51, 51));
        txt_vendido_caldo.setText("Vendido");
        jPanel1.add(txt_vendido_caldo, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 490, 90, 80));

        btx_regresar.setText("REGRESAR");
        btx_regresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btx_regresarActionPerformed(evt);
            }
        });
        jPanel1.add(btx_regresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 610, 110, -1));

        btx_recibo.setText("RECIBO");
        btx_recibo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btx_reciboActionPerformed(evt);
            }
        });
        jPanel1.add(btx_recibo, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 580, 110, -1));

        btx_total.setText("TOTAL");
        btx_total.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btx_totalActionPerformed(evt);
            }
        });
        jPanel1.add(btx_total, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 550, 110, -1));

        txt_precio_caldo.setText("5000");
        jPanel1.add(txt_precio_caldo, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 590, -1, -1));

        txt_nombre_caldoCostilla.setText("Combo Caldo De Costilla");
        jPanel1.add(txt_nombre_caldoCostilla, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 570, -1, -1));

        jLabel38.setText("Cantidad Seleccionada:");
        jPanel1.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 610, -1, -1));

        jLabel39.setText("Precio:");
        jPanel1.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 590, -1, 20));

        jLabel40.setText("Nombre:");
        jPanel1.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 570, -1, -1));

        txt_precio_tinto.setText("5000");
        jPanel1.add(txt_precio_tinto, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 590, -1, -1));

        txt_nombre_tinto.setText("Tinto");
        jPanel1.add(txt_nombre_tinto, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 570, -1, -1));

        jLabel32.setText("Cantidad Seleccionada:");
        jPanel1.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 610, 140, -1));

        jLabel33.setText("Precio:");
        jPanel1.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 590, -1, 20));

        jLabel34.setText("Nombre:");
        jPanel1.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 570, -1, -1));

        txt_precio_tamal.setText("5000");
        jPanel1.add(txt_precio_tamal, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 590, -1, -1));

        txt_nombre_comboTamal.setText("Combo Tamal");
        jPanel1.add(txt_nombre_comboTamal, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 570, -1, -1));

        jLabel26.setText("Cantidad Seleccionada:");
        jPanel1.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 610, 140, -1));

        jLabel27.setText("Precio:");
        jPanel1.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 590, -1, 20));

        jLabel28.setText("Nombre:");
        jPanel1.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 570, -1, -1));

        txt_precio_cafe.setText("5000");
        jPanel1.add(txt_precio_cafe, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 280, -1, -1));

        txt_nombre_cafe.setText("Café");
        jPanel1.add(txt_nombre_cafe, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 260, -1, -1));

        jLabel20.setText("Cantidad Seleccionada:");
        jPanel1.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 300, 140, -1));

        jLabel21.setText("Precio:");
        jPanel1.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 280, -1, 20));

        jLabel22.setText("Nombre:");
        jPanel1.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 260, -1, -1));

        txt_precio_cruasan.setText("5000");
        jPanel1.add(txt_precio_cruasan, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 280, -1, -1));

        txt_nombre_crusan.setText("Cruasán");
        jPanel1.add(txt_nombre_crusan, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 260, -1, -1));

        jLabel14.setText("Cantidad Seleccionada:");
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 300, 140, -1));

        jLabel15.setText("Precio:");
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 280, -1, 20));

        jLabel16.setText("Nombre:");
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 260, -1, -1));

        txt_precio_frapuccino.setText("5000");
        jPanel1.add(txt_precio_frapuccino, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 280, -1, -1));

        txt_nombre_frapuccino.setText("Frapuccino");
        jPanel1.add(txt_nombre_frapuccino, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 260, -1, -1));
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, -1, -1));

        jLabel7.setText("Cantidad Seleccionada:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 300, 140, -1));

        jLabel6.setText("Precio:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, -1, 20));

        jLabel5.setText("Nombre:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 260, -1, -1));

        txt_usuario.setForeground(new java.awt.Color(255, 255, 255));
        txt_usuario.setText("jLabel41");
        jPanel1.add(txt_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 50, -1, -1));
        txt_usuario.getAccessibleContext().setAccessibleName("txt_usuario");

        txt_cantidad_frapuccino.setForeground(new java.awt.Color(255, 255, 255));
        txt_cantidad_frapuccino.setText("0");
        jPanel1.add(txt_cantidad_frapuccino, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 120, 20, -1));

        txt_cantidad_cafe.setForeground(new java.awt.Color(255, 255, 255));
        txt_cantidad_cafe.setText("0");
        jPanel1.add(txt_cantidad_cafe, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 120, 20, -1));

        txt_cantidad_cruasan.setForeground(new java.awt.Color(255, 255, 255));
        txt_cantidad_cruasan.setText("0");
        jPanel1.add(txt_cantidad_cruasan, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 120, 20, -1));

        txt_cantidad_tamal.setForeground(new java.awt.Color(255, 255, 255));
        txt_cantidad_tamal.setText("0");
        jPanel1.add(txt_cantidad_tamal, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 420, 20, -1));

        txt_cantidad_tinto.setForeground(new java.awt.Color(255, 255, 255));
        txt_cantidad_tinto.setText("0");
        jPanel1.add(txt_cantidad_tinto, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 420, 20, -1));

        txt_cantidad_costilla.setForeground(new java.awt.Color(255, 255, 255));
        txt_cantidad_costilla.setText("0");
        jPanel1.add(txt_cantidad_costilla, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 420, 20, -1));

        btn_aumentar_cafe.setText("+");
        btn_aumentar_cafe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_aumentar_cafeActionPerformed(evt);
            }
        });
        jPanel1.add(btn_aumentar_cafe, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 320, 60, -1));

        btn_aumentar_frapu.setText("+");
        btn_aumentar_frapu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_aumentar_frapuActionPerformed(evt);
            }
        });
        jPanel1.add(btn_aumentar_frapu, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 320, 60, -1));

        btn_restar_cafe.setText("-");
        btn_restar_cafe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_restar_cafeActionPerformed(evt);
            }
        });
        jPanel1.add(btn_restar_cafe, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 320, 60, -1));

        btn_restar_frapu.setText("-");
        btn_restar_frapu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_restar_frapuActionPerformed(evt);
            }
        });
        jPanel1.add(btn_restar_frapu, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 320, 60, -1));

        btn_aumentar_cruasan.setText("+");
        btn_aumentar_cruasan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_aumentar_cruasanActionPerformed(evt);
            }
        });
        jPanel1.add(btn_aumentar_cruasan, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 320, 60, -1));

        btn_restar_cruasan.setText("-");
        btn_restar_cruasan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_restar_cruasanActionPerformed(evt);
            }
        });
        jPanel1.add(btn_restar_cruasan, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 320, 60, -1));

        btn_restar_tamal.setText("-");
        btn_restar_tamal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_restar_tamalActionPerformed(evt);
            }
        });
        jPanel1.add(btn_restar_tamal, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 630, 60, -1));

        btn_aumentar_tamal.setText("+");
        btn_aumentar_tamal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_aumentar_tamalActionPerformed(evt);
            }
        });
        jPanel1.add(btn_aumentar_tamal, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 630, 60, -1));

        btn_restar_tinto.setText("-");
        btn_restar_tinto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_restar_tintoActionPerformed(evt);
            }
        });
        jPanel1.add(btn_restar_tinto, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 630, 60, -1));

        btn_aumentar_tinto.setText("+");
        btn_aumentar_tinto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_aumentar_tintoActionPerformed(evt);
            }
        });
        jPanel1.add(btn_aumentar_tinto, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 630, 60, -1));

        btn_aumentar_caldo.setText("+");
        btn_aumentar_caldo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_aumentar_caldoActionPerformed(evt);
            }
        });
        jPanel1.add(btn_aumentar_caldo, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 630, 60, -1));

        btn_restar_caldo.setText("-");
        btn_restar_caldo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_restar_caldoActionPerformed(evt);
            }
        });
        jPanel1.add(btn_restar_caldo, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 630, 60, -1));

        btn_agregar_frapu.setText("AGREGAR");
        btn_agregar_frapu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregar_frapuActionPerformed(evt);
            }
        });
        jPanel1.add(btn_agregar_frapu, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 350, -1, -1));

        btn_agregar_cafe.setText("AGREGAR");
        btn_agregar_cafe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregar_cafeActionPerformed(evt);
            }
        });
        jPanel1.add(btn_agregar_cafe, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 350, -1, -1));

        btn_agregar_cruasan.setText("AGREGAR");
        btn_agregar_cruasan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregar_cruasanActionPerformed(evt);
            }
        });
        jPanel1.add(btn_agregar_cruasan, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 350, -1, -1));

        btn_agregar_tamal.setText("AGREGAR");
        btn_agregar_tamal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregar_tamalActionPerformed(evt);
            }
        });
        jPanel1.add(btn_agregar_tamal, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 660, -1, -1));

        btn_agregar_tinto.setText("AGREGAR");
        btn_agregar_tinto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregar_tintoActionPerformed(evt);
            }
        });
        jPanel1.add(btn_agregar_tinto, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 660, -1, -1));

        btn_agregar_caldo.setText("AGREGAR");
        btn_agregar_caldo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregar_caldoActionPerformed(evt);
            }
        });
        jPanel1.add(btn_agregar_caldo, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 660, -1, -1));

        txt_cant_agre_cafe.setText("0");
        jPanel1.add(txt_cant_agre_cafe, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 300, -1, -1));

        txt_cant_agre_frapu.setText("0");
        jPanel1.add(txt_cant_agre_frapu, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 300, -1, -1));

        txt_cant_agre_cruasan.setText("0");
        jPanel1.add(txt_cant_agre_cruasan, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 300, -1, -1));

        txt_cant_agre_tamal.setText("0");
        jPanel1.add(txt_cant_agre_tamal, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 610, 20, -1));

        txt_cant_agre_tinto.setText("0");
        jPanel1.add(txt_cant_agre_tinto, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 610, 20, -1));

        txt_cant_agre_costilla.setText("0");
        jPanel1.add(txt_cant_agre_costilla, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 610, 20, -1));

        txt_vendido_frapu.setBackground(new java.awt.Color(255, 255, 255));
        txt_vendido_frapu.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        txt_vendido_frapu.setForeground(new java.awt.Color(255, 51, 51));
        txt_vendido_frapu.setText("Vendido");
        jPanel1.add(txt_vendido_frapu, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 160, 90, 80));

        txt_vendido_caffe.setBackground(new java.awt.Color(255, 255, 255));
        txt_vendido_caffe.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        txt_vendido_caffe.setForeground(new java.awt.Color(255, 51, 51));
        txt_vendido_caffe.setText("Vendido");
        jPanel1.add(txt_vendido_caffe, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 160, 90, 80));

        txt_vendido_cruasan.setBackground(new java.awt.Color(255, 255, 255));
        txt_vendido_cruasan.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        txt_vendido_cruasan.setForeground(new java.awt.Color(255, 51, 51));
        txt_vendido_cruasan.setText("Vendido");
        jPanel1.add(txt_vendido_cruasan, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 160, 90, 80));

        txt_vendido_tamal.setBackground(new java.awt.Color(255, 255, 255));
        txt_vendido_tamal.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        txt_vendido_tamal.setForeground(new java.awt.Color(255, 51, 51));
        txt_vendido_tamal.setText("Vendido");
        jPanel1.add(txt_vendido_tamal, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 490, 90, 80));

        txt_vendido_tinto.setBackground(new java.awt.Color(255, 255, 255));
        txt_vendido_tinto.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        txt_vendido_tinto.setForeground(new java.awt.Color(255, 51, 51));
        txt_vendido_tinto.setText("Vendido");
        jPanel1.add(txt_vendido_tinto, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 490, 90, 80));

        btx_salir.setBackground(new java.awt.Color(255, 102, 102));
        btx_salir.setFont(new java.awt.Font("Segoe UI Variable", 1, 24)); // NOI18N
        btx_salir.setForeground(new java.awt.Color(255, 255, 255));
        btx_salir.setText("SALIR");
        btx_salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btx_salirActionPerformed(evt);
            }
        });
        jPanel1.add(btx_salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 640, 130, 50));

        jPanel2.setBackground(new java.awt.Color(189, 157, 118));

        txt_iva.setEditable(false);
        txt_iva.setText("19");

        txt_total.setEditable(false);
        txt_total.setText("0.0");

        txt_sub_total.setEditable(false);
        txt_sub_total.setText("0.0");

        jLabel2.setText("Sub Total");

        jLabel3.setText("Iva%");

        jLabel4.setText("Total");

        table_factura.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(table_factura);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(84, 84, 84)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_iva, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(txt_sub_total, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txt_total, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(43, 43, 43))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_sub_total, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_iva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_total, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(163, 163, 163))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 110, 330, 430));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/4fondo.jpeg"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 8, 1220, 687));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btx_totalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btx_totalActionPerformed
        if (factura.getTamanno()>0) {
            int total = 0;
            int columnaCantidad = 2; // Índice de la columna que contiene las cantidades en el modelo

            for (int i = 0; i < modelo.getRowCount(); i++) {
                int cantidad = Integer.parseInt((String) modelo.getValueAt(i, columnaCantidad));
                total += cantidad;
            }
            txt_sub_total.setText(String.valueOf(total));
            float totalIva=total+(total*0.19f);
            txt_total.setText(String.valueOf(totalIva));
            btx_recibo.setEnabled(true);
        }
    }//GEN-LAST:event_btx_totalActionPerformed

    private void btx_regresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btx_regresarActionPerformed

        VentanaClientes vp=new VentanaClientes(datosClientes, enVenta);
        vp.setVisible(true);
        
        dispose();
    }//GEN-LAST:event_btx_regresarActionPerformed

    private void btn_aumentar_frapuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_aumentar_frapuActionPerformed
        aumentar(txt_cant_agre_frapu, txt_cantidad_frapuccino, enVenta.getCabeza().getProducto(), btn_aumentar_frapu, btn_restar_frapu,btn_agregar_frapu);
    }//GEN-LAST:event_btn_aumentar_frapuActionPerformed

    private void btn_restar_frapuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_restar_frapuActionPerformed
        restar(txt_cant_agre_frapu, txt_cantidad_frapuccino, btn_aumentar_frapu, btn_restar_frapu, enVenta.getCabeza().getProducto(),btn_agregar_frapu);
    }//GEN-LAST:event_btn_restar_frapuActionPerformed

    private void btn_agregar_cafeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregar_cafeActionPerformed
        agregar(modelo, txt_cant_agre_cafe, factura,btn_restar_cafe, enVenta.getCabeza().getSiguiente().getProducto(),btn_agregar_cafe);
    }//GEN-LAST:event_btn_agregar_cafeActionPerformed

    private void btn_aumentar_cafeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_aumentar_cafeActionPerformed
        aumentar(txt_cant_agre_cafe, txt_cantidad_cafe, enVenta.getCabeza().getSiguiente().getProducto(), btn_aumentar_cafe, btn_restar_cafe,btn_agregar_cafe);
    }//GEN-LAST:event_btn_aumentar_cafeActionPerformed

    private void btn_restar_cafeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_restar_cafeActionPerformed
        restar(txt_cant_agre_cafe, txt_cantidad_cafe, btn_aumentar_cafe, btn_restar_cafe, enVenta.getCabeza().getSiguiente().getProducto(),btn_agregar_cafe);
    }//GEN-LAST:event_btn_restar_cafeActionPerformed

    private void btn_aumentar_cruasanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_aumentar_cruasanActionPerformed
        aumentar(txt_cant_agre_cruasan, txt_cantidad_cruasan, enVenta.getCabeza().getSiguiente().getSiguiente().getProducto(), btn_aumentar_cruasan, btn_restar_cruasan,btn_agregar_cruasan);
    }//GEN-LAST:event_btn_aumentar_cruasanActionPerformed

    private void btn_restar_cruasanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_restar_cruasanActionPerformed
        restar(txt_cant_agre_cruasan, txt_cantidad_cruasan, btn_aumentar_cruasan, btn_restar_cruasan, enVenta.getCabeza().getSiguiente().getSiguiente().getProducto(),btn_agregar_cruasan);
    }//GEN-LAST:event_btn_restar_cruasanActionPerformed

    private void btn_aumentar_tamalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_aumentar_tamalActionPerformed
        aumentar(txt_cant_agre_tamal, txt_cantidad_tamal, enVenta.getCabeza().getSiguiente().getSiguiente().getSiguiente().getProducto(), btn_aumentar_tamal, btn_restar_tamal,btn_agregar_tamal);
    }//GEN-LAST:event_btn_aumentar_tamalActionPerformed

    private void btn_restar_tamalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_restar_tamalActionPerformed
        restar(txt_cant_agre_tamal, txt_cantidad_tamal, btn_aumentar_tamal, btn_restar_tamal, enVenta.getCabeza().getSiguiente().getSiguiente().getSiguiente().getProducto(),btn_agregar_tamal);
    }//GEN-LAST:event_btn_restar_tamalActionPerformed

    private void btn_aumentar_tintoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_aumentar_tintoActionPerformed
        aumentar(txt_cant_agre_tinto, txt_cantidad_tinto, enVenta.getCabeza().getSiguiente().getSiguiente().getSiguiente().getSiguiente().getProducto(), btn_aumentar_tinto, btn_restar_tinto,btn_agregar_tinto);
    }//GEN-LAST:event_btn_aumentar_tintoActionPerformed

    private void btn_restar_tintoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_restar_tintoActionPerformed
        restar(txt_cant_agre_tinto, txt_cantidad_tinto, btn_aumentar_tinto, btn_restar_tinto, enVenta.getCabeza().getSiguiente().getSiguiente().getSiguiente().getSiguiente().getProducto(),btn_agregar_tinto);
    }//GEN-LAST:event_btn_restar_tintoActionPerformed

    private void btn_aumentar_caldoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_aumentar_caldoActionPerformed
        aumentar(txt_cant_agre_costilla, txt_cantidad_costilla, enVenta.getCabeza().getSiguiente().getSiguiente().getSiguiente().getSiguiente().getSiguiente().getProducto(), btn_aumentar_caldo, btn_restar_caldo,btn_agregar_caldo);
    }//GEN-LAST:event_btn_aumentar_caldoActionPerformed

    private void btn_restar_caldoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_restar_caldoActionPerformed
        restar(txt_cant_agre_costilla, txt_cantidad_costilla, btn_aumentar_caldo, btn_restar_caldo, enVenta.getCabeza().getSiguiente().getSiguiente().getSiguiente().getSiguiente().getSiguiente().getProducto(),btn_agregar_caldo);
    }//GEN-LAST:event_btn_restar_caldoActionPerformed

    private void btn_agregar_frapuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregar_frapuActionPerformed
        agregar(modelo, txt_cant_agre_frapu, factura,btn_restar_frapu, enVenta.getCabeza().getProducto(),btn_agregar_frapu);
    }//GEN-LAST:event_btn_agregar_frapuActionPerformed

    private void btn_agregar_cruasanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregar_cruasanActionPerformed
        agregar(modelo, txt_cant_agre_cruasan, factura,btn_restar_cruasan, enVenta.getCabeza().getSiguiente().getSiguiente().getProducto(),btn_agregar_cruasan);
    }//GEN-LAST:event_btn_agregar_cruasanActionPerformed

    private void btn_agregar_tamalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregar_tamalActionPerformed
        agregar(modelo, txt_cant_agre_tamal, factura,btn_restar_tamal, enVenta.getCabeza().getSiguiente().getSiguiente().getSiguiente().getProducto(),btn_agregar_tamal);
    }//GEN-LAST:event_btn_agregar_tamalActionPerformed

    private void btn_agregar_tintoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregar_tintoActionPerformed
        agregar(modelo, txt_cant_agre_tinto, factura,btn_aumentar_tinto, enVenta.getCabeza().getSiguiente().getSiguiente().getSiguiente().getSiguiente().getProducto(),btn_agregar_tinto);
    }//GEN-LAST:event_btn_agregar_tintoActionPerformed

    private void btn_agregar_caldoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregar_caldoActionPerformed
        agregar(modelo, txt_cant_agre_costilla, factura,btn_restar_caldo, enVenta.getCabeza().getSiguiente().getSiguiente().getSiguiente().getSiguiente().getSiguiente().getProducto(),btn_agregar_caldo);
    }//GEN-LAST:event_btn_agregar_caldoActionPerformed

    private void btx_reciboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btx_reciboActionPerformed
        int filas = modelo.getRowCount();
        int columnas = modelo.getColumnCount();

        String datosFactura = datosClientes.getCabeza().getCliente().getNombre() + " " + datosClientes.getCabeza().getCliente().getId()
                + "\n" + "Descripción             Cantidad            Precio Total"
                + "\n";

        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
            Object valor = modelo.getValueAt(fila, columna);
            datosFactura += String.format("%-25s", valor.toString()); // Ajusta el ancho según tus necesidades
            }
            datosFactura += "\n";
        }   
        datosFactura += "Sub Total: " + txt_sub_total.getText() + "\n";
        datosFactura += "19% de IVA" + "\n";
        datosFactura += "Total: " + txt_total.getText() + "\n";
        
        guardarFactura(datosFactura,"Factura_"+datosClientes.getCabeza().getCliente().getNombre());
        System.out.println(datosFactura);
        
        VentanaAgradecimiento vp=new VentanaAgradecimiento(datosClientes, enVenta);
        vp.setVisible(true);
        
        dispose();
    }//GEN-LAST:event_btx_reciboActionPerformed

    private void btx_salirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btx_salirActionPerformed
        JOptionPane.showMessageDialog(null, "Por favor regrese pronto.", "Salida", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }//GEN-LAST:event_btx_salirActionPerformed
    void aumentar(JLabel txt_cant_agre,JLabel txt_cantidad,Producto venta,JButton btn_aumentar,JButton btn_restar,JButton btn_agregar){
        if(Integer.parseInt(txt_cant_agre.getText())==0) {
            btn_agregar.setEnabled(false);
            
        }
        else{
            btn_agregar.setEnabled(true);
            
        }
        if(Integer.parseInt(txt_cant_agre.getText())+venta.getCantidad()==Integer.parseInt(txt_cant_agre.getText())) {
            btn_aumentar.setEnabled(false);
            
        }
        else{
                int aux1=venta.getCantidad()-1;
                venta.setCantidad(aux1);
                btn_restar.setEnabled(true);
                txt_cantidad.setText(String.valueOf(aux1));
                int aux2=Integer.parseInt(txt_cant_agre.getText())+1;
                txt_cant_agre.setText(String.valueOf(aux2));
                btx_regresar.setEnabled(false);
                if(Integer.parseInt(txt_cant_agre.getText())+venta.getCantidad()==venta.getCantidad()||Integer.parseInt(txt_cantidad.getText())==0) {
                    btn_aumentar.setEnabled(false);
                }
                if(Integer.parseInt(txt_cant_agre.getText())==0) {
                    btn_agregar.setEnabled(false);
                }
                else{
                    btn_agregar.setEnabled(true);
            }
        }
    } 
    void restar(JLabel txt_cant_agre,JLabel txt_cantidad,JButton btn_aumentar, JButton btn_restar,Producto venta,JButton btn_agregar){
        if(venta.getCantidad()==0|Integer.parseInt(txt_cant_agre.getText())==0) {
            btn_agregar.setEnabled(false);
        }
        else{
            btn_agregar.setEnabled(true);
            btx_regresar.setEnabled(false);
        }
        if(Integer.parseInt(txt_cant_agre.getText())==0) {
            btn_restar.setEnabled(false);
        }
        else{
            int aux1=venta.getCantidad()+1;
            venta.setCantidad(aux1);
            btn_aumentar.setEnabled(true);
            btx_regresar.setEnabled(false);
            txt_cantidad.setText(String.valueOf(aux1));
            int aux2=Integer.parseInt(txt_cant_agre.getText())-1;
            txt_cant_agre.setText(String.valueOf(aux2));
            
            if(Integer.parseInt(txt_cant_agre.getText())==0) {
                btn_restar.setEnabled(false);
                btx_regresar.setEnabled(true);
            }
            if(venta.getCantidad()==0|Integer.parseInt(txt_cant_agre.getText())<=0) {
                btn_agregar.setEnabled(false);
            }
            else{
                btn_agregar.setEnabled(true);
                btx_regresar.setEnabled(false);
            }
        }
    }
    void agregar(DefaultTableModel modelo, JLabel txt_cant_agre, ListaProducto factura,JButton btn_restar, Producto venta,JButton btn_agregar) {
    String nombreProducto = venta.getNombre();
    String cantidadProducto = txt_cant_agre.getText();
    String precioProducto = String.valueOf(venta.getPrecio());
    if(Integer.parseInt(cantidadProducto)==0) {
                 btn_agregar.setEnabled(false);
            }
    int aux = Integer.parseInt(cantidadProducto) * Integer.parseInt(precioProducto);
    
    
    for (int i = 0; i < modelo.getRowCount(); i++) {
        String nombreEnTabla = (String) modelo.getValueAt(i, 0);
        if (nombreEnTabla.equals(nombreProducto)) {
            int cantidadEnTabla = Integer.parseInt((String) modelo.getValueAt(i, 1));
            int cantidadNueva = cantidadEnTabla + Integer.parseInt(cantidadProducto);
            int nuevoTotal = cantidadNueva * Integer.parseInt(precioProducto);
            
            modelo.setValueAt(String.valueOf(cantidadNueva), i, 1);
            modelo.setValueAt(String.valueOf(nuevoTotal), i, 2);
            factura.getCabeza().getProducto().setCantidad(cantidadNueva);
            btn_restar.setEnabled(false);
            
            txt_cant_agre.setText(String.valueOf(0));
            
            return; 
        }
    }
    
    
    String[] info = new String[3];
    info[0] = nombreProducto;
    info[1] = cantidadProducto;
    info[2] = String.valueOf(aux);
    
    modelo.addRow(info);
    factura.insertar(new Producto(nombreProducto, Integer.parseInt(precioProducto), Integer.parseInt(cantidadProducto)));
    btn_restar.setEnabled(false);
    if(Integer.parseInt(cantidadProducto)==0) {
        btn_agregar.setEnabled(false);
    }
    txt_cant_agre.setText(String.valueOf(0));
    
    factura.imprimir();
    
        System.out.println("vista.VentanaProductos.agregar()");
    
    
}
    static void guardarFactura(String contenido,String nombreArchivo){
        
        String rutaArchivo = System.getProperty("user.home") + "/Desktop/"+nombreArchivo+".txt";

        try {
            FileWriter escritor = new FileWriter(rutaArchivo);
            escritor.write(contenido);
            escritor.close();
            System.out.println("La nota se ha guardado correctamente en el escritorio.");
        } catch (IOException e) {
            System.out.println("Ha ocurrido un error al guardar la nota: " + e.getMessage());
        }
    
    }
    public static boolean comprobarVentaTotal(JLabel txt_cantidad,JLabel txt_vendido){
        if(Integer.parseInt(txt_cantidad.getText())==0) {
            txt_vendido.setVisible(true);
            return true;
        }
        else{
            return false;
        } 
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VentanaProductos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VentanaProductos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VentanaProductos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaProductos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaProductos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_agregar_cafe;
    private javax.swing.JButton btn_agregar_caldo;
    private javax.swing.JButton btn_agregar_cruasan;
    private javax.swing.JButton btn_agregar_frapu;
    private javax.swing.JButton btn_agregar_tamal;
    private javax.swing.JButton btn_agregar_tinto;
    private javax.swing.JButton btn_aumentar_cafe;
    private javax.swing.JButton btn_aumentar_caldo;
    private javax.swing.JButton btn_aumentar_cruasan;
    private javax.swing.JButton btn_aumentar_frapu;
    private javax.swing.JButton btn_aumentar_tamal;
    private javax.swing.JButton btn_aumentar_tinto;
    private javax.swing.JButton btn_restar_cafe;
    private javax.swing.JButton btn_restar_caldo;
    private javax.swing.JButton btn_restar_cruasan;
    private javax.swing.JButton btn_restar_frapu;
    private javax.swing.JButton btn_restar_tamal;
    private javax.swing.JButton btn_restar_tinto;
    private javax.swing.JButton btx_recibo;
    private javax.swing.JButton btx_regresar;
    private javax.swing.JButton btx_salir;
    private javax.swing.JButton btx_total;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable table_factura;
    private javax.swing.JLabel txt_cant_agre_cafe;
    private javax.swing.JLabel txt_cant_agre_costilla;
    private javax.swing.JLabel txt_cant_agre_cruasan;
    private javax.swing.JLabel txt_cant_agre_frapu;
    private javax.swing.JLabel txt_cant_agre_tamal;
    private javax.swing.JLabel txt_cant_agre_tinto;
    private javax.swing.JLabel txt_cantidad_cafe;
    private javax.swing.JLabel txt_cantidad_costilla;
    private javax.swing.JLabel txt_cantidad_cruasan;
    private javax.swing.JLabel txt_cantidad_frapuccino;
    private javax.swing.JLabel txt_cantidad_tamal;
    private javax.swing.JLabel txt_cantidad_tinto;
    private javax.swing.JTextField txt_iva;
    private javax.swing.JLabel txt_nombre_cafe;
    private javax.swing.JLabel txt_nombre_caldoCostilla;
    private javax.swing.JLabel txt_nombre_comboTamal;
    private javax.swing.JLabel txt_nombre_crusan;
    private javax.swing.JLabel txt_nombre_frapuccino;
    private javax.swing.JLabel txt_nombre_tinto;
    private javax.swing.JLabel txt_precio_cafe;
    private javax.swing.JLabel txt_precio_caldo;
    private javax.swing.JLabel txt_precio_cruasan;
    private javax.swing.JLabel txt_precio_frapuccino;
    private javax.swing.JLabel txt_precio_tamal;
    private javax.swing.JLabel txt_precio_tinto;
    private javax.swing.JTextField txt_sub_total;
    private javax.swing.JTextField txt_total;
    private javax.swing.JLabel txt_usuario;
    private javax.swing.JLabel txt_vendido_caffe;
    private javax.swing.JLabel txt_vendido_caldo;
    private javax.swing.JLabel txt_vendido_cruasan;
    private javax.swing.JLabel txt_vendido_frapu;
    private javax.swing.JLabel txt_vendido_tamal;
    private javax.swing.JLabel txt_vendido_tinto;
    // End of variables declaration//GEN-END:variables
    public ColaCliente getDatosClientes() {
        return datosClientes;
    }

    public void setDatosClientes(ColaCliente datosClientes) {
        this.datosClientes = datosClientes;
    }
// End of variables declaration                   
  class FondoPanel extends JPanel
    {
        private Image imagen;
        
        @Override
        public void paint(Graphics g)
        {
            imagen = new ImageIcon(getClass().getResource("/imagenes/4fondo.jpeg")).getImage();
            
            g.drawImage(imagen,0, 0, getWidth(), getHeight(),this);
            
            setOpaque(false);
            
            super.paint(g);
        }
    }
    
}
