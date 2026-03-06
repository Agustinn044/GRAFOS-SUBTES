
package prueba;
import java.awt.Color;
import java.awt.event.ItemEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class Pantalla3 extends javax.swing.JFrame {
    
 private Main main; 

    public Pantalla3() {
        initComponents();
    }
    
        public Pantalla3(Main main) {
        this.main = main; 
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        nombreEstacionIda = new javax.swing.JTextField();
        nombreEstacionLlegada = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        btnEnter = new javax.swing.JButton();
        btnSalirPrograma3 = new javax.swing.JButton();
        comboEstaciones1 = new javax.swing.JComboBox<>();
        comboLineas1 = new javax.swing.JComboBox<>();
        comboLineas2 = new javax.swing.JComboBox<>();
        comboEstaciones2 = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 204));

        jLabel1.setFont(new java.awt.Font("Mongolian Baiti", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 102));
        jLabel1.setText("CAMINO MAS CORTO");
        jLabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.orange, java.awt.Color.red, java.awt.Color.black, java.awt.Color.black));

        nombreEstacionIda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombreEstacionIdaActionPerformed(evt);
            }
        });

        nombreEstacionLlegada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombreEstacionLlegadaActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        jLabel2.setText("ESTACION DE IDA");
        jLabel2.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(153, 153, 0), new java.awt.Color(0, 0, 0)));

        jLabel3.setBackground(new java.awt.Color(204, 204, 255));
        jLabel3.setFont(new java.awt.Font("Dialog", 1, 11)); // NOI18N
        jLabel3.setText("ESTACION DE LLEGADA");
        jLabel3.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 0, 0), new java.awt.Color(0, 0, 0), new java.awt.Color(153, 153, 0), new java.awt.Color(0, 0, 0)));

        jButton1.setBackground(new java.awt.Color(204, 255, 204));
        jButton1.setFont(new java.awt.Font("Verdana", 3, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(0, 0, 153));
        jButton1.setText("<- VOLVER");
        jButton1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jButton1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jButton1MouseExited(evt);
            }
        });
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        btnEnter.setText("ENTER");
        btnEnter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEnterActionPerformed(evt);
            }
        });

        btnSalirPrograma3.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btnSalirPrograma3.setForeground(new java.awt.Color(204, 0, 0));
        btnSalirPrograma3.setText("X");
        btnSalirPrograma3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        btnSalirPrograma3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSalirPrograma3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSalirPrograma3MouseExited(evt);
            }
        });
        btnSalirPrograma3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirPrograma3ActionPerformed(evt);
            }
        });

        comboEstaciones1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Estaciones:" }));
        comboEstaciones1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                comboEstaciones1ItemStateChanged(evt);
            }
        });

        comboLineas1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar Linea", "LINEA A", "LINEA B", "LINEA C", "LINEA D", "LINEA E", "LINEA H" }));
        comboLineas1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                comboLineas1ItemStateChanged(evt);
            }
        });
        comboLineas1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboLineas1ActionPerformed(evt);
            }
        });

        comboLineas2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar Linea", "LINEA A", "LINEA B", "LINEA C", "LINEA D", "LINEA E", "LINEA H" }));
        comboLineas2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                comboLineas2ItemStateChanged(evt);
            }
        });

        comboEstaciones2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Estaciones:" }));
        comboEstaciones2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                comboEstaciones2ItemStateChanged(evt);
            }
        });
        comboEstaciones2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                comboEstaciones2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(nombreEstacionIda, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboLineas1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboEstaciones1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(142, 142, 142)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 187, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(nombreEstacionLlegada, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboLineas2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(comboEstaciones2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(130, 130, 130))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(262, 262, 262))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSalirPrograma3, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(477, 477, 477)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(532, 532, 532)
                        .addComponent(btnEnter)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnSalirPrograma3))
                .addGap(7, 7, 7)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEnter)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nombreEstacionIda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nombreEstacionLlegada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboEstaciones1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboLineas1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboLineas2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboEstaciones2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    Pantalla panta = new Pantalla(main);
    panta.setVisible(true); 
    panta.setLocationRelativeTo(null); 
    dispose(); 
    }//GEN-LAST:event_jButton1ActionPerformed

    private void nombreEstacionIdaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombreEstacionIdaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nombreEstacionIdaActionPerformed

    private void nombreEstacionLlegadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombreEstacionLlegadaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nombreEstacionLlegadaActionPerformed

    private void btnEnterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnterActionPerformed
    String estacionIda = nombreEstacionIda.getText();
    String estacionLlegada = nombreEstacionLlegada.getText();
    int intentosIda = 0, IntentosVuelta = 0, Intentos = 0;
   
    while (main.BuscarEstacion1(estacionIda ) == -1) {
        Intentos++;
        if (Intentos > 3) { 
            JOptionPane.showMessageDialog(this, "Se superó el número máximo de intentos. Operación cancelada.", "Error", JOptionPane.ERROR_MESSAGE);
            return; 
        }
        
        JOptionPane.showMessageDialog(this, "La estación de ida no se encontró. Por favor, ingrese nuevamente.", "Error", JOptionPane.ERROR_MESSAGE);
        estacionIda = JOptionPane.showInputDialog(this, "Ingrese el nombre de la estación de ida:");

        if (estacionIda == null || estacionIda.trim().isEmpty()) {
            return; 
        }
    }
    
        nombreEstacionIda.setText(estacionIda);
        intentosIda = main.BuscarEstacion1(estacionIda);
        Intentos = 0;
    
        while (main.BuscarEstacion1(estacionLlegada) == -1) {
            Intentos++;
            if (Intentos > 3) { 
                 JOptionPane.showMessageDialog(this, "Se superó el número máximo de intentos. Operación cancelada.", "Error", JOptionPane.ERROR_MESSAGE);
            return; 
            }
        
        JOptionPane.showMessageDialog(this, "La estación de llegada no se encontró. Por favor, ingrese nuevamente.", "Error", JOptionPane.ERROR_MESSAGE);
        estacionLlegada = JOptionPane.showInputDialog(this, "Ingrese el nombre de la estación de llegada:");

        if (estacionIda == null || estacionIda.trim().isEmpty()) {
            return; 
        }
    }
        nombreEstacionLlegada.setText(estacionLlegada);
        IntentosVuelta = main.BuscarEstacion1(estacionLlegada); 
        if(intentosIda != IntentosVuelta){
            main.hallarCaminoAbreviado(intentosIda, IntentosVuelta);
        }else{
            JOptionPane.showMessageDialog(this, "La estacion de ida: " + estacionIda + " coincide con la estacion de llegada: " + estacionLlegada, "Cuidado!", JOptionPane.WARNING_MESSAGE);
        }
            this.comboLineas2.setSelectedIndex(0);
            this.comboLineas1.setSelectedIndex(0);
            this.comboEstaciones1.setSelectedIndex(0);
            this.comboEstaciones2.setSelectedIndex(0);
            nombreEstacionIda.setText("");
            nombreEstacionLlegada.setText("");
    }//GEN-LAST:event_btnEnterActionPerformed
    
    public String[] datos(String datos ){
        String[] informacion = null; //le paso null xq sino queda desbalanceado el box;
        int i;
        
        String[] estaciones = DatosEstaciones.ESTACIONES;
        
        if(datos.equalsIgnoreCase("Linea A")){
              informacion = new String[19];
               for (i = 0; i <= 17; i++) {
                informacion[i+1] = estaciones[i];
            }
        } 
         if(datos.equalsIgnoreCase("Linea B")){
               informacion = new String[18];          
               for (i = 19; i <= 35; i++) {
                informacion[i-18] = estaciones[i];
            }
        } 
         if(datos.equalsIgnoreCase("Linea C")){
                informacion = new String[10];     
               for (i = 36; i <= 44; i++) {
                informacion[i-35] = estaciones[i];
            }
        } 
        if(datos.equalsIgnoreCase("Linea D")){
               informacion = new String[17];
            for (i = 45; i <= 60; i++) {
                informacion[i-44] = estaciones[i];
            }
        } 
        if(datos.equalsIgnoreCase("Linea E")){
                informacion = new String[18];    
               for (i = 61; i <= 77; i++) {
                informacion[i-60] = estaciones[i];
            }
        } 
         if(datos.equalsIgnoreCase("Linea H")){
                informacion = new String[12];     
               for (i = 79; i <= 89; i++) {
                informacion[i-78] = estaciones[i];
            }      
         } 
         informacion[0] = "Estaciones:" ;
        return informacion;
    }
    
    private void btnSalirPrograma3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirPrograma3ActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSalirPrograma3ActionPerformed

    private void btnSalirPrograma3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSalirPrograma3MouseEntered
        btnSalirPrograma3.setBackground(Color.red);
        btnSalirPrograma3.setForeground(Color.white);        
    }//GEN-LAST:event_btnSalirPrograma3MouseEntered

    private void btnSalirPrograma3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSalirPrograma3MouseExited
        btnSalirPrograma3.setBackground(Color.white);
        btnSalirPrograma3.setForeground(Color.red);   
    }//GEN-LAST:event_btnSalirPrograma3MouseExited

    private void jButton1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseEntered
        jButton1.setBackground(new java.awt.Color(0, 0, 153));
        jButton1.setForeground(new java.awt.Color(204, 255, 204));
    }//GEN-LAST:event_jButton1MouseEntered

    private void jButton1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseExited
        jButton1.setBackground(new java.awt.Color(204, 255, 204));
        jButton1.setForeground(new java.awt.Color(0, 0, 153));
    }//GEN-LAST:event_jButton1MouseExited

    
    private void comboLineas1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboLineas1ActionPerformed

    }//GEN-LAST:event_comboLineas1ActionPerformed

    private void comboLineas1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_comboLineas1ItemStateChanged
        if(evt.getStateChange() == ItemEvent.SELECTED){
            if(this.comboLineas1.getSelectedIndex() > 0){
                this.comboEstaciones1.setModel(new DefaultComboBoxModel(this.datos(this.comboLineas1.getSelectedItem().toString())));
            }
        }
    }//GEN-LAST:event_comboLineas1ItemStateChanged

    private void comboLineas2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_comboLineas2ItemStateChanged
        if(evt.getStateChange() == ItemEvent.SELECTED){
            if(this.comboLineas2.getSelectedIndex() > 0){
                this.comboEstaciones2.setModel(new DefaultComboBoxModel(this.datos(this.comboLineas2.getSelectedItem().toString())));
            }
        }
    }//GEN-LAST:event_comboLineas2ItemStateChanged

    private void comboEstaciones2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_comboEstaciones2MouseClicked

    }//GEN-LAST:event_comboEstaciones2MouseClicked

    private void comboEstaciones1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_comboEstaciones1ItemStateChanged
       String selectedItem = this.comboEstaciones1.getSelectedItem().toString();
        this.nombreEstacionIda.setText(selectedItem);        // TODO add your handling code here:
    }//GEN-LAST:event_comboEstaciones1ItemStateChanged

    private void comboEstaciones2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_comboEstaciones2ItemStateChanged
       String selectedItem = this.comboEstaciones2.getSelectedItem().toString();
        this.nombreEstacionLlegada.setText(selectedItem);
    }//GEN-LAST:event_comboEstaciones2ItemStateChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEnter;
    private javax.swing.JButton btnSalirPrograma3;
    private javax.swing.JComboBox<String> comboEstaciones1;
    private javax.swing.JComboBox<String> comboEstaciones2;
    private javax.swing.JComboBox<String> comboLineas1;
    private javax.swing.JComboBox<String> comboLineas2;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField nombreEstacionIda;
    private javax.swing.JTextField nombreEstacionLlegada;
    // End of variables declaration//GEN-END:variables
}
