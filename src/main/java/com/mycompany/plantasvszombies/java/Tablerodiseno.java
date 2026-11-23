
package com.mycompany.plantasvszombies.java;

public class Tablerodiseno extends javax.swing.JFrame {
    private Juego juego;
    private javax.swing.Timer timer;
     private javax.swing.JPanel[][] casillas;
    
    private javax.swing.ImageIcon zombieNormal;
    private javax.swing.ImageIcon zombieCaracono;
    private javax.swing.ImageIcon zombieSaltador;
    private javax.swing.ImageIcon iconoGirasol;
    private javax.swing.ImageIcon iconoLanzaguisantes;
    private javax.swing.ImageIcon iconoNuez;
    private javax.swing.ImageIcon iconoCarnivora;
    private javax.swing.ImageIcon iconoSol;
    private javax.swing.ImageIcon iconoPodadora;
    
    private String plantaSeleccionada = null;
    
    private javax.swing.JLabel contadorSoles;
    
    private java.util.List<javax.swing.JLabel> podadorasDibujadas = new java.util.ArrayList<>();
    
    private javax.swing.ImageIcon cargarIcono(String ruta, int ancho, int alto) {
        java.awt.Image img = new javax.swing.ImageIcon(getClass().getResource(ruta)).getImage();
        return new javax.swing.ImageIcon(img.getScaledInstance(ancho, alto, java.awt.Image.SCALE_SMOOTH));
    }
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Tablerodiseno.class.getName());

    /**
     * Creates new form Tablerodiseno
     */
    public Tablerodiseno() {
        initComponents();

        casillas = new javax.swing.JPanel[][] {
            {c_0_0, c_0_1, c_0_2, c_0_3, c_0_4, c_0_5, c_0_6, c_0_7, c_0_8},
            {c_1_0, c_1_1, c_1_2, c_1_3, c_1_4, c_1_5, c_1_6, c_1_7, c_1_8},
            {c_2_0, c_2_1, c_2_2, c_2_3, c_2_4, c_2_5, c_2_6, c_2_7, c_2_8},
            {c_3_0, c_3_1, c_3_2, c_3_3, c_3_4, c_3_5, c_3_6, c_3_7, c_3_8},
            {c_4_0, c_4_1, c_4_2, c_4_3, c_4_4, c_4_5, c_4_6, c_4_7, c_4_8}
        };
        
        for (javax.swing.JPanel[] fila : casillas) {
            for (javax.swing.JPanel p : fila) {
                p.setLayout(new java.awt.BorderLayout());
            }
        }
        
        zombieNormal   = cargarIcono("/images/zombieNormal.png", 75, 90);
        zombieCaracono = cargarIcono("/images/zombieCaracono.png", 75, 90);
        zombieSaltador = cargarIcono("/images/zombieSaltador.png", 75, 90);
        
        iconoGirasol = cargarIcono("/images/GirasolHD.png", 65, 70);
        iconoLanzaguisantes = cargarIcono("/images/LanzaguisantesHD.png", 65, 70);
        iconoNuez = cargarIcono("/images/nuez.png", 65, 70);
        iconoCarnivora = cargarIcono("/images/planta-carnivora.png", 65, 70);
        iconoSol = cargarIcono("/images/Sun_PvZ2.png", 40, 40);
        iconoPodadora = cargarIcono("/images/podadora.png", 55, 45);


        for (int i = 0; i < casillas.length; i++) {
            for (int j = 0; j < casillas[i].length; j++) {

                final int fila = i;
                final int columna = j;

                casillas[i][j].addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(java.awt.event.MouseEvent evt) {
                        detectarClick(fila, columna);
                    }
                });
            }
        }

        juego = new Juego();
        
        contadorSoles = new javax.swing.JLabel("150");

        contadorSoles.setFont(
            new java.awt.Font("Arial", java.awt.Font.BOLD, 20)
        );

        contadorSoles.setForeground(java.awt.Color.BLACK);

        contadorSoles.setHorizontalAlignment(
            javax.swing.SwingConstants.CENTER
        );

        getContentPane().add(
            contadorSoles,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(
                260, 67, 75, 25
            ),
            0
        );

        timer = new javax.swing.Timer(1000, e -> {
            juego.actualizarJuego();
            repintar();
            
            if (juego.estaTerminado()){
                timer.stop();
                if (juego.verificarVictoria()) {
                    javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "¡Ganaste! Defendiste tu jardin.",
                        "Victoria",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE
                    );
                } else {
                    javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Los zombies comieron tu cerebro.",
                        "Derrota",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        timer.start();
    }

    
    private void detectarClick(int fila, int columna) {

        if (juego.estaTerminado()) {
            return;
        }

        if (juego.recogerSol(fila, columna)) {
            repintar();
            return;
        }

        if (plantaSeleccionada == null) {
            return;
        }

        Plantas nuevaPlanta = null;

        switch (plantaSeleccionada) {

            case "Girasol":
                nuevaPlanta = new Girasol(fila, columna);
                break;

            case "Lanzaguisantes":
                nuevaPlanta = new Lanzaguisantes(fila, columna);
                break;

            case "Nuez":
                nuevaPlanta = new Nuez(fila, columna);
                break;

            case "Carnivora":
                nuevaPlanta = new PlantaCarnivora(fila, columna);
                break;
        }

        if (nuevaPlanta == null) {
            return;
        }

        if (juego.comprarPlanta(nuevaPlanta)) {

            System.out.println(
                "Planta colocada en fila " + fila
                + ", columna " + columna
            );

            plantaSeleccionada = null;

            repintar();

        } else {

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "No tienes suficientes soles o la casilla está ocupada."
            );
        }
    }


    
    private void seleccionarPlanta(String tipo) {
        plantaSeleccionada = tipo;
    }
    
    private javax.swing.ImageIcon iconoDe(Zombies z) {
        if (z instanceof ZombieCaracono) {
            return zombieCaracono;
        }
        if (z instanceof ZombieSaltador) {
            return zombieSaltador;
        }
        return zombieNormal;
    }
    
    private javax.swing.ImageIcon iconoDePlanta(Plantas p) {

        if (p instanceof Girasol) {
            return iconoGirasol;
        }
        if (p instanceof Lanzaguisantes) {
            return iconoLanzaguisantes;
        }
        if (p instanceof Nuez) {
            return iconoNuez;
        }
        if (p instanceof PlantaCarnivora) {
            return iconoCarnivora;
        }
        return null;
    }
    
    private void agregarImagen(
            javax.swing.JPanel panel,
            javax.swing.ImageIcon icono,
            int x, int y,
            int ancho, int alto,
            int fila, int columna) {

        javax.swing.JLabel etiqueta = new javax.swing.JLabel(icono);

        etiqueta.setBounds(x, y, ancho, alto);

        etiqueta.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                detectarClick(fila, columna);
            }
        });

        panel.add(etiqueta, 0);
    }
    
    
    private void repintar() {

        Tablero tablero = juego.getTablero();
        
        for (javax.swing.JLabel l : podadorasDibujadas) {
            getContentPane().remove(l);
        }
        podadorasDibujadas.clear();

        for (javax.swing.JPanel[] fila : casillas) {
            for (javax.swing.JPanel p : fila) {
                p.removeAll();
                p.setLayout(null);
                p.setOpaque(false);
            }
        }

        for (int f = 0; f < tablero.getFilas(); f++) {
            for (int c = 0; c < tablero.getColumnas(); c++) {

                Plantas planta = tablero.getPlanta(f, c);

                if (planta != null) {
                    agregarImagen(
                        casillas[f][c],
                        iconoDePlanta(planta),
                        5, 10, 65, 70,
                        f, c
                    );
                }
            }
        }

        for (Zombies z : tablero.getZombies()) {

            int f = z.getPosicionX();
            int c = z.getPosicionY();

            if (f >= 0 && f < 5 && c >= 0 && c < 9) {
                agregarImagen(
                    casillas[f][c],
                    iconoDe(z),
                    10, 0, 65, 85,
                    f, c
                );
            }
        }

        for (int f = 0; f < 5; f++) {
            for (int c = 0; c < 9; c++) {

                if (juego.haySol(f, c)) {
                    agregarImagen(
                        casillas[f][c],
                        iconoSol,
                        15, 5, 40, 40,
                        f, c
                    );
                }
            }
        }

        for (int f = 0; f < 5; f++) {
            if (tablero.tienePodadora(f)) {
                javax.swing.JLabel podadora = new javax.swing.JLabel(iconoPodadora);
                getContentPane().add(
                    podadora,
                    new org.netbeans.lib.awtextra.AbsoluteConstraints(
                        200, casillas[f][0].getY() + 40, 55, 45
                    ),
                    0
                );
                podadorasDibujadas.add(podadora);
            }
        }

        if (contadorSoles != null) {
            contadorSoles.setText(
                String.valueOf(juego.getSoles())
            );
        }

        for (javax.swing.JPanel[] fila : casillas) {
            for (javax.swing.JPanel p : fila) {
                p.revalidate();
                p.repaint();
            }
        }
        
        getContentPane().revalidate();
        getContentPane().repaint();
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tarjetaGirasol = new javax.swing.JLabel();
        tarjetaLanzaguisantes = new javax.swing.JLabel();
        tarjetaNuez = new javax.swing.JLabel();
        tarjetaCarnivora = new javax.swing.JLabel();
        inventario = new javax.swing.JLabel();
        c_4_8 = new javax.swing.JPanel();
        c_4_7 = new javax.swing.JPanel();
        c_4_6 = new javax.swing.JPanel();
        c_4_5 = new javax.swing.JPanel();
        c_4_4 = new javax.swing.JPanel();
        c_4_3 = new javax.swing.JPanel();
        c_4_2 = new javax.swing.JPanel();
        c_4_1 = new javax.swing.JPanel();
        c_4_0 = new javax.swing.JPanel();
        c_3_8 = new javax.swing.JPanel();
        c_3_7 = new javax.swing.JPanel();
        c_3_6 = new javax.swing.JPanel();
        c_3_5 = new javax.swing.JPanel();
        c_3_4 = new javax.swing.JPanel();
        c_3_3 = new javax.swing.JPanel();
        c_3_2 = new javax.swing.JPanel();
        c_3_1 = new javax.swing.JPanel();
        c_3_0 = new javax.swing.JPanel();
        c_2_8 = new javax.swing.JPanel();
        c_2_7 = new javax.swing.JPanel();
        c_2_6 = new javax.swing.JPanel();
        c_2_5 = new javax.swing.JPanel();
        c_2_4 = new javax.swing.JPanel();
        c_2_3 = new javax.swing.JPanel();
        c_2_2 = new javax.swing.JPanel();
        c_2_1 = new javax.swing.JPanel();
        c_2_0 = new javax.swing.JPanel();
        c_1_8 = new javax.swing.JPanel();
        c_1_7 = new javax.swing.JPanel();
        c_1_6 = new javax.swing.JPanel();
        c_1_5 = new javax.swing.JPanel();
        c_1_4 = new javax.swing.JPanel();
        c_1_3 = new javax.swing.JPanel();
        c_1_2 = new javax.swing.JPanel();
        c_1_1 = new javax.swing.JPanel();
        c_1_0 = new javax.swing.JPanel();
        c_0_8 = new javax.swing.JPanel();
        c_0_7 = new javax.swing.JPanel();
        c_0_6 = new javax.swing.JPanel();
        c_0_5 = new javax.swing.JPanel();
        c_0_4 = new javax.swing.JPanel();
        c_0_3 = new javax.swing.JPanel();
        c_0_2 = new javax.swing.JPanel();
        c_0_1 = new javax.swing.JPanel();
        c_0_0 = new javax.swing.JPanel();
        imagenFondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(1400, 600));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tarjetaGirasol.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/tarjetaGirasol.png"))); // NOI18N
        tarjetaGirasol.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tarjetaGirasolMouseClicked(evt);
            }
        });
        getContentPane().add(tarjetaGirasol, new org.netbeans.lib.awtextra.AbsoluteConstraints(348, 15, 50, 70));

        tarjetaLanzaguisantes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/tarjetaLanzaguisantes.png"))); // NOI18N
        tarjetaLanzaguisantes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tarjetaLanzaguisantesMouseClicked(evt);
            }
        });
        getContentPane().add(tarjetaLanzaguisantes, new org.netbeans.lib.awtextra.AbsoluteConstraints(408, 15, 50, 70));

        tarjetaNuez.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/tarjetaNuez.png"))); // NOI18N
        tarjetaNuez.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tarjetaNuezMouseClicked(evt);
            }
        });
        getContentPane().add(tarjetaNuez, new org.netbeans.lib.awtextra.AbsoluteConstraints(468, 15, 50, 70));

        tarjetaCarnivora.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/tarjetaPlantaCarnivora.png"))); // NOI18N
        tarjetaCarnivora.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tarjetaCarnivoraMouseClicked(evt);
            }
        });
        getContentPane().add(tarjetaCarnivora, new org.netbeans.lib.awtextra.AbsoluteConstraints(528, 15, 50, 70));

        inventario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/inventario.png"))); // NOI18N
        getContentPane().add(inventario, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 8, 446, 87));

        c_4_8.setOpaque(false);
        c_4_8.setPreferredSize(new java.awt.Dimension(75, 90));
        c_4_8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_4_8MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_4_8Layout = new javax.swing.GroupLayout(c_4_8);
        c_4_8.setLayout(c_4_8Layout);
        c_4_8Layout.setHorizontalGroup(
            c_4_8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_4_8Layout.setVerticalGroup(
            c_4_8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_4_8, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 480, -1, -1));

        c_4_7.setOpaque(false);
        c_4_7.setPreferredSize(new java.awt.Dimension(75, 90));
        c_4_7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_4_7MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_4_7Layout = new javax.swing.GroupLayout(c_4_7);
        c_4_7.setLayout(c_4_7Layout);
        c_4_7Layout.setHorizontalGroup(
            c_4_7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_4_7Layout.setVerticalGroup(
            c_4_7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_4_7, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 480, -1, -1));

        c_4_6.setOpaque(false);
        c_4_6.setPreferredSize(new java.awt.Dimension(75, 90));
        c_4_6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_4_6MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_4_6Layout = new javax.swing.GroupLayout(c_4_6);
        c_4_6.setLayout(c_4_6Layout);
        c_4_6Layout.setHorizontalGroup(
            c_4_6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_4_6Layout.setVerticalGroup(
            c_4_6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_4_6, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 480, -1, -1));

        c_4_5.setOpaque(false);
        c_4_5.setPreferredSize(new java.awt.Dimension(75, 90));
        c_4_5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_4_5MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_4_5Layout = new javax.swing.GroupLayout(c_4_5);
        c_4_5.setLayout(c_4_5Layout);
        c_4_5Layout.setHorizontalGroup(
            c_4_5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_4_5Layout.setVerticalGroup(
            c_4_5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_4_5, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 480, -1, -1));

        c_4_4.setOpaque(false);
        c_4_4.setPreferredSize(new java.awt.Dimension(75, 90));
        c_4_4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_4_4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_4_4Layout = new javax.swing.GroupLayout(c_4_4);
        c_4_4.setLayout(c_4_4Layout);
        c_4_4Layout.setHorizontalGroup(
            c_4_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_4_4Layout.setVerticalGroup(
            c_4_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_4_4, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 480, -1, -1));

        c_4_3.setOpaque(false);
        c_4_3.setPreferredSize(new java.awt.Dimension(75, 90));
        c_4_3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_4_3MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_4_3Layout = new javax.swing.GroupLayout(c_4_3);
        c_4_3.setLayout(c_4_3Layout);
        c_4_3Layout.setHorizontalGroup(
            c_4_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_4_3Layout.setVerticalGroup(
            c_4_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_4_3, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 480, -1, -1));

        c_4_2.setOpaque(false);
        c_4_2.setPreferredSize(new java.awt.Dimension(75, 90));
        c_4_2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_4_2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_4_2Layout = new javax.swing.GroupLayout(c_4_2);
        c_4_2.setLayout(c_4_2Layout);
        c_4_2Layout.setHorizontalGroup(
            c_4_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_4_2Layout.setVerticalGroup(
            c_4_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_4_2, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 480, -1, -1));

        c_4_1.setOpaque(false);
        c_4_1.setPreferredSize(new java.awt.Dimension(75, 90));
        c_4_1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_4_1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_4_1Layout = new javax.swing.GroupLayout(c_4_1);
        c_4_1.setLayout(c_4_1Layout);
        c_4_1Layout.setHorizontalGroup(
            c_4_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_4_1Layout.setVerticalGroup(
            c_4_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_4_1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 480, -1, -1));

        c_4_0.setOpaque(false);
        c_4_0.setPreferredSize(new java.awt.Dimension(75, 90));
        c_4_0.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_4_0MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_4_0Layout = new javax.swing.GroupLayout(c_4_0);
        c_4_0.setLayout(c_4_0Layout);
        c_4_0Layout.setHorizontalGroup(
            c_4_0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_4_0Layout.setVerticalGroup(
            c_4_0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_4_0, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 480, -1, -1));

        c_3_8.setOpaque(false);
        c_3_8.setPreferredSize(new java.awt.Dimension(75, 90));
        c_3_8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_3_8MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_3_8Layout = new javax.swing.GroupLayout(c_3_8);
        c_3_8.setLayout(c_3_8Layout);
        c_3_8Layout.setHorizontalGroup(
            c_3_8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_3_8Layout.setVerticalGroup(
            c_3_8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_3_8, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 380, -1, -1));

        c_3_7.setOpaque(false);
        c_3_7.setPreferredSize(new java.awt.Dimension(75, 90));
        c_3_7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_3_7MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_3_7Layout = new javax.swing.GroupLayout(c_3_7);
        c_3_7.setLayout(c_3_7Layout);
        c_3_7Layout.setHorizontalGroup(
            c_3_7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_3_7Layout.setVerticalGroup(
            c_3_7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_3_7, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 380, -1, -1));

        c_3_6.setOpaque(false);
        c_3_6.setPreferredSize(new java.awt.Dimension(75, 90));
        c_3_6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_3_6MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_3_6Layout = new javax.swing.GroupLayout(c_3_6);
        c_3_6.setLayout(c_3_6Layout);
        c_3_6Layout.setHorizontalGroup(
            c_3_6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_3_6Layout.setVerticalGroup(
            c_3_6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_3_6, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 380, -1, -1));

        c_3_5.setOpaque(false);
        c_3_5.setPreferredSize(new java.awt.Dimension(75, 90));
        c_3_5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_3_5MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_3_5Layout = new javax.swing.GroupLayout(c_3_5);
        c_3_5.setLayout(c_3_5Layout);
        c_3_5Layout.setHorizontalGroup(
            c_3_5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_3_5Layout.setVerticalGroup(
            c_3_5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_3_5, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 380, -1, -1));

        c_3_4.setOpaque(false);
        c_3_4.setPreferredSize(new java.awt.Dimension(75, 90));
        c_3_4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_3_4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_3_4Layout = new javax.swing.GroupLayout(c_3_4);
        c_3_4.setLayout(c_3_4Layout);
        c_3_4Layout.setHorizontalGroup(
            c_3_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_3_4Layout.setVerticalGroup(
            c_3_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_3_4, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 380, -1, -1));

        c_3_3.setOpaque(false);
        c_3_3.setPreferredSize(new java.awt.Dimension(75, 90));
        c_3_3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_3_3MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_3_3Layout = new javax.swing.GroupLayout(c_3_3);
        c_3_3.setLayout(c_3_3Layout);
        c_3_3Layout.setHorizontalGroup(
            c_3_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_3_3Layout.setVerticalGroup(
            c_3_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_3_3, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 380, -1, -1));

        c_3_2.setOpaque(false);
        c_3_2.setPreferredSize(new java.awt.Dimension(75, 90));
        c_3_2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_3_2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_3_2Layout = new javax.swing.GroupLayout(c_3_2);
        c_3_2.setLayout(c_3_2Layout);
        c_3_2Layout.setHorizontalGroup(
            c_3_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_3_2Layout.setVerticalGroup(
            c_3_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_3_2, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 380, -1, -1));

        c_3_1.setOpaque(false);
        c_3_1.setPreferredSize(new java.awt.Dimension(75, 90));
        c_3_1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_3_1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_3_1Layout = new javax.swing.GroupLayout(c_3_1);
        c_3_1.setLayout(c_3_1Layout);
        c_3_1Layout.setHorizontalGroup(
            c_3_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_3_1Layout.setVerticalGroup(
            c_3_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_3_1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 380, -1, -1));

        c_3_0.setOpaque(false);
        c_3_0.setPreferredSize(new java.awt.Dimension(75, 90));
        c_3_0.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_3_0MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_3_0Layout = new javax.swing.GroupLayout(c_3_0);
        c_3_0.setLayout(c_3_0Layout);
        c_3_0Layout.setHorizontalGroup(
            c_3_0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_3_0Layout.setVerticalGroup(
            c_3_0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_3_0, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 380, -1, -1));

        c_2_8.setOpaque(false);
        c_2_8.setPreferredSize(new java.awt.Dimension(75, 95));
        c_2_8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_2_8MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_2_8Layout = new javax.swing.GroupLayout(c_2_8);
        c_2_8.setLayout(c_2_8Layout);
        c_2_8Layout.setHorizontalGroup(
            c_2_8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_2_8Layout.setVerticalGroup(
            c_2_8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 95, Short.MAX_VALUE)
        );

        getContentPane().add(c_2_8, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 280, -1, -1));

        c_2_7.setOpaque(false);
        c_2_7.setPreferredSize(new java.awt.Dimension(75, 95));
        c_2_7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_2_7MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_2_7Layout = new javax.swing.GroupLayout(c_2_7);
        c_2_7.setLayout(c_2_7Layout);
        c_2_7Layout.setHorizontalGroup(
            c_2_7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_2_7Layout.setVerticalGroup(
            c_2_7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 95, Short.MAX_VALUE)
        );

        getContentPane().add(c_2_7, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 280, -1, -1));

        c_2_6.setOpaque(false);
        c_2_6.setPreferredSize(new java.awt.Dimension(75, 95));
        c_2_6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_2_6MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_2_6Layout = new javax.swing.GroupLayout(c_2_6);
        c_2_6.setLayout(c_2_6Layout);
        c_2_6Layout.setHorizontalGroup(
            c_2_6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_2_6Layout.setVerticalGroup(
            c_2_6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 95, Short.MAX_VALUE)
        );

        getContentPane().add(c_2_6, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 280, -1, -1));

        c_2_5.setOpaque(false);
        c_2_5.setPreferredSize(new java.awt.Dimension(75, 95));
        c_2_5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_2_5MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_2_5Layout = new javax.swing.GroupLayout(c_2_5);
        c_2_5.setLayout(c_2_5Layout);
        c_2_5Layout.setHorizontalGroup(
            c_2_5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_2_5Layout.setVerticalGroup(
            c_2_5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 95, Short.MAX_VALUE)
        );

        getContentPane().add(c_2_5, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 280, -1, -1));

        c_2_4.setOpaque(false);
        c_2_4.setPreferredSize(new java.awt.Dimension(75, 95));
        c_2_4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_2_4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_2_4Layout = new javax.swing.GroupLayout(c_2_4);
        c_2_4.setLayout(c_2_4Layout);
        c_2_4Layout.setHorizontalGroup(
            c_2_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_2_4Layout.setVerticalGroup(
            c_2_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 95, Short.MAX_VALUE)
        );

        getContentPane().add(c_2_4, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 280, -1, -1));

        c_2_3.setOpaque(false);
        c_2_3.setPreferredSize(new java.awt.Dimension(75, 95));
        c_2_3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_2_3MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_2_3Layout = new javax.swing.GroupLayout(c_2_3);
        c_2_3.setLayout(c_2_3Layout);
        c_2_3Layout.setHorizontalGroup(
            c_2_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_2_3Layout.setVerticalGroup(
            c_2_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 95, Short.MAX_VALUE)
        );

        getContentPane().add(c_2_3, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 280, -1, -1));

        c_2_2.setOpaque(false);
        c_2_2.setPreferredSize(new java.awt.Dimension(75, 95));
        c_2_2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_2_2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_2_2Layout = new javax.swing.GroupLayout(c_2_2);
        c_2_2.setLayout(c_2_2Layout);
        c_2_2Layout.setHorizontalGroup(
            c_2_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_2_2Layout.setVerticalGroup(
            c_2_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 95, Short.MAX_VALUE)
        );

        getContentPane().add(c_2_2, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 280, -1, -1));

        c_2_1.setOpaque(false);
        c_2_1.setPreferredSize(new java.awt.Dimension(75, 95));
        c_2_1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_2_1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_2_1Layout = new javax.swing.GroupLayout(c_2_1);
        c_2_1.setLayout(c_2_1Layout);
        c_2_1Layout.setHorizontalGroup(
            c_2_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_2_1Layout.setVerticalGroup(
            c_2_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 95, Short.MAX_VALUE)
        );

        getContentPane().add(c_2_1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 280, -1, -1));

        c_2_0.setOpaque(false);
        c_2_0.setPreferredSize(new java.awt.Dimension(75, 95));
        c_2_0.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_2_0MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_2_0Layout = new javax.swing.GroupLayout(c_2_0);
        c_2_0.setLayout(c_2_0Layout);
        c_2_0Layout.setHorizontalGroup(
            c_2_0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_2_0Layout.setVerticalGroup(
            c_2_0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 95, Short.MAX_VALUE)
        );

        getContentPane().add(c_2_0, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 280, -1, -1));

        c_1_8.setOpaque(false);
        c_1_8.setPreferredSize(new java.awt.Dimension(75, 90));
        c_1_8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_1_8MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_1_8Layout = new javax.swing.GroupLayout(c_1_8);
        c_1_8.setLayout(c_1_8Layout);
        c_1_8Layout.setHorizontalGroup(
            c_1_8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_1_8Layout.setVerticalGroup(
            c_1_8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_1_8, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 180, -1, -1));

        c_1_7.setOpaque(false);
        c_1_7.setPreferredSize(new java.awt.Dimension(75, 90));
        c_1_7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_1_7MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_1_7Layout = new javax.swing.GroupLayout(c_1_7);
        c_1_7.setLayout(c_1_7Layout);
        c_1_7Layout.setHorizontalGroup(
            c_1_7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_1_7Layout.setVerticalGroup(
            c_1_7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_1_7, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 180, -1, -1));

        c_1_6.setOpaque(false);
        c_1_6.setPreferredSize(new java.awt.Dimension(75, 90));
        c_1_6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_1_6MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_1_6Layout = new javax.swing.GroupLayout(c_1_6);
        c_1_6.setLayout(c_1_6Layout);
        c_1_6Layout.setHorizontalGroup(
            c_1_6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_1_6Layout.setVerticalGroup(
            c_1_6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_1_6, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 180, -1, -1));

        c_1_5.setOpaque(false);
        c_1_5.setPreferredSize(new java.awt.Dimension(75, 90));
        c_1_5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_1_5MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_1_5Layout = new javax.swing.GroupLayout(c_1_5);
        c_1_5.setLayout(c_1_5Layout);
        c_1_5Layout.setHorizontalGroup(
            c_1_5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_1_5Layout.setVerticalGroup(
            c_1_5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_1_5, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 180, -1, -1));

        c_1_4.setOpaque(false);
        c_1_4.setPreferredSize(new java.awt.Dimension(75, 90));
        c_1_4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_1_4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_1_4Layout = new javax.swing.GroupLayout(c_1_4);
        c_1_4.setLayout(c_1_4Layout);
        c_1_4Layout.setHorizontalGroup(
            c_1_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_1_4Layout.setVerticalGroup(
            c_1_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_1_4, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 180, -1, -1));

        c_1_3.setOpaque(false);
        c_1_3.setPreferredSize(new java.awt.Dimension(75, 90));
        c_1_3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_1_3MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_1_3Layout = new javax.swing.GroupLayout(c_1_3);
        c_1_3.setLayout(c_1_3Layout);
        c_1_3Layout.setHorizontalGroup(
            c_1_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_1_3Layout.setVerticalGroup(
            c_1_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_1_3, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 180, -1, -1));

        c_1_2.setOpaque(false);
        c_1_2.setPreferredSize(new java.awt.Dimension(75, 90));
        c_1_2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_1_2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_1_2Layout = new javax.swing.GroupLayout(c_1_2);
        c_1_2.setLayout(c_1_2Layout);
        c_1_2Layout.setHorizontalGroup(
            c_1_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_1_2Layout.setVerticalGroup(
            c_1_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_1_2, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 180, -1, -1));

        c_1_1.setOpaque(false);
        c_1_1.setPreferredSize(new java.awt.Dimension(75, 90));
        c_1_1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_1_1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_1_1Layout = new javax.swing.GroupLayout(c_1_1);
        c_1_1.setLayout(c_1_1Layout);
        c_1_1Layout.setHorizontalGroup(
            c_1_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_1_1Layout.setVerticalGroup(
            c_1_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_1_1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 180, -1, -1));

        c_1_0.setOpaque(false);
        c_1_0.setPreferredSize(new java.awt.Dimension(75, 90));
        c_1_0.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_1_0MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_1_0Layout = new javax.swing.GroupLayout(c_1_0);
        c_1_0.setLayout(c_1_0Layout);
        c_1_0Layout.setHorizontalGroup(
            c_1_0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_1_0Layout.setVerticalGroup(
            c_1_0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        getContentPane().add(c_1_0, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 180, -1, -1));

        c_0_8.setOpaque(false);
        c_0_8.setPreferredSize(new java.awt.Dimension(75, 75));
        c_0_8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_0_8MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_0_8Layout = new javax.swing.GroupLayout(c_0_8);
        c_0_8.setLayout(c_0_8Layout);
        c_0_8Layout.setHorizontalGroup(
            c_0_8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_0_8Layout.setVerticalGroup(
            c_0_8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );

        getContentPane().add(c_0_8, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 100, -1, -1));

        c_0_7.setOpaque(false);
        c_0_7.setPreferredSize(new java.awt.Dimension(75, 75));
        c_0_7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_0_7MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_0_7Layout = new javax.swing.GroupLayout(c_0_7);
        c_0_7.setLayout(c_0_7Layout);
        c_0_7Layout.setHorizontalGroup(
            c_0_7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_0_7Layout.setVerticalGroup(
            c_0_7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );

        getContentPane().add(c_0_7, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 100, -1, -1));

        c_0_6.setOpaque(false);
        c_0_6.setPreferredSize(new java.awt.Dimension(75, 75));
        c_0_6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_0_6MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_0_6Layout = new javax.swing.GroupLayout(c_0_6);
        c_0_6.setLayout(c_0_6Layout);
        c_0_6Layout.setHorizontalGroup(
            c_0_6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_0_6Layout.setVerticalGroup(
            c_0_6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );

        getContentPane().add(c_0_6, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 100, -1, -1));

        c_0_5.setOpaque(false);
        c_0_5.setPreferredSize(new java.awt.Dimension(75, 75));
        c_0_5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_0_5MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_0_5Layout = new javax.swing.GroupLayout(c_0_5);
        c_0_5.setLayout(c_0_5Layout);
        c_0_5Layout.setHorizontalGroup(
            c_0_5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_0_5Layout.setVerticalGroup(
            c_0_5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );

        getContentPane().add(c_0_5, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 100, -1, -1));

        c_0_4.setOpaque(false);
        c_0_4.setPreferredSize(new java.awt.Dimension(75, 75));
        c_0_4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_0_4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_0_4Layout = new javax.swing.GroupLayout(c_0_4);
        c_0_4.setLayout(c_0_4Layout);
        c_0_4Layout.setHorizontalGroup(
            c_0_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_0_4Layout.setVerticalGroup(
            c_0_4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );

        getContentPane().add(c_0_4, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 100, -1, -1));

        c_0_3.setOpaque(false);
        c_0_3.setPreferredSize(new java.awt.Dimension(75, 75));
        c_0_3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_0_3MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_0_3Layout = new javax.swing.GroupLayout(c_0_3);
        c_0_3.setLayout(c_0_3Layout);
        c_0_3Layout.setHorizontalGroup(
            c_0_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_0_3Layout.setVerticalGroup(
            c_0_3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );

        getContentPane().add(c_0_3, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 100, -1, -1));

        c_0_2.setOpaque(false);
        c_0_2.setPreferredSize(new java.awt.Dimension(75, 75));
        c_0_2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_0_2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_0_2Layout = new javax.swing.GroupLayout(c_0_2);
        c_0_2.setLayout(c_0_2Layout);
        c_0_2Layout.setHorizontalGroup(
            c_0_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_0_2Layout.setVerticalGroup(
            c_0_2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );

        getContentPane().add(c_0_2, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 100, -1, -1));

        c_0_1.setOpaque(false);
        c_0_1.setPreferredSize(new java.awt.Dimension(75, 75));
        c_0_1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_0_1MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_0_1Layout = new javax.swing.GroupLayout(c_0_1);
        c_0_1.setLayout(c_0_1Layout);
        c_0_1Layout.setHorizontalGroup(
            c_0_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_0_1Layout.setVerticalGroup(
            c_0_1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );

        getContentPane().add(c_0_1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 100, -1, -1));

        c_0_0.setOpaque(false);
        c_0_0.setPreferredSize(new java.awt.Dimension(75, 75));
        c_0_0.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                c_0_0MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout c_0_0Layout = new javax.swing.GroupLayout(c_0_0);
        c_0_0.setLayout(c_0_0Layout);
        c_0_0Layout.setHorizontalGroup(
            c_0_0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );
        c_0_0Layout.setVerticalGroup(
            c_0_0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 75, Short.MAX_VALUE)
        );

        getContentPane().add(c_0_0, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 100, -1, -1));

        imagenFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/background.jpg"))); // NOI18N
        getContentPane().add(imagenFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void c_0_1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_0_1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_0_1MouseClicked

    private void c_0_0MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_0_0MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_0_0MouseClicked

    private void c_0_2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_0_2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_0_2MouseClicked

    private void c_0_3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_0_3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_0_3MouseClicked

    private void c_0_4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_0_4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_0_4MouseClicked

    private void c_0_5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_0_5MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_0_5MouseClicked

    private void c_0_6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_0_6MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_0_6MouseClicked

    private void c_0_7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_0_7MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_0_7MouseClicked

    private void c_0_8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_0_8MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_0_8MouseClicked

    private void c_1_0MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_1_0MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_1_0MouseClicked

    private void c_1_1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_1_1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_1_1MouseClicked

    private void c_1_2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_1_2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_1_2MouseClicked

    private void c_1_3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_1_3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_1_3MouseClicked

    private void c_1_4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_1_4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_1_4MouseClicked

    private void c_1_5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_1_5MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_1_5MouseClicked

    private void c_1_6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_1_6MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_1_6MouseClicked

    private void c_1_7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_1_7MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_1_7MouseClicked

    private void c_1_8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_1_8MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_1_8MouseClicked

    private void c_2_0MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_2_0MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_2_0MouseClicked

    private void c_2_1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_2_1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_2_1MouseClicked

    private void c_2_2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_2_2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_2_2MouseClicked

    private void c_2_3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_2_3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_2_3MouseClicked

    private void c_2_4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_2_4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_2_4MouseClicked

    private void c_2_5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_2_5MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_2_5MouseClicked

    private void c_2_6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_2_6MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_2_6MouseClicked

    private void c_2_7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_2_7MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_2_7MouseClicked

    private void c_2_8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_2_8MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_2_8MouseClicked

    private void c_3_0MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_3_0MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_3_0MouseClicked

    private void c_3_1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_3_1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_3_1MouseClicked

    private void c_3_2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_3_2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_3_2MouseClicked

    private void c_3_3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_3_3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_3_3MouseClicked

    private void c_3_4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_3_4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_3_4MouseClicked

    private void c_3_5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_3_5MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_3_5MouseClicked

    private void c_3_6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_3_6MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_3_6MouseClicked

    private void c_3_7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_3_7MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_3_7MouseClicked

    private void c_3_8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_3_8MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_3_8MouseClicked

    private void c_4_0MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_4_0MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_4_0MouseClicked

    private void c_4_1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_4_1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_4_1MouseClicked

    private void c_4_2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_4_2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_4_2MouseClicked

    private void c_4_3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_4_3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_4_3MouseClicked

    private void c_4_4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_4_4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_4_4MouseClicked

    private void c_4_5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_4_5MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_4_5MouseClicked

    private void c_4_6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_4_6MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_4_6MouseClicked

    private void c_4_7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_4_7MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_4_7MouseClicked

    private void c_4_8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_c_4_8MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_c_4_8MouseClicked

    private void tarjetaGirasolMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tarjetaGirasolMouseClicked
        seleccionarPlanta("Girasol");
    }//GEN-LAST:event_tarjetaGirasolMouseClicked

    private void tarjetaLanzaguisantesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tarjetaLanzaguisantesMouseClicked
        seleccionarPlanta("Lanzaguisantes");
    }//GEN-LAST:event_tarjetaLanzaguisantesMouseClicked

    private void tarjetaNuezMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tarjetaNuezMouseClicked
        seleccionarPlanta("Nuez");
    }//GEN-LAST:event_tarjetaNuezMouseClicked

    private void tarjetaCarnivoraMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tarjetaCarnivoraMouseClicked
        seleccionarPlanta("Carnivora");
    }//GEN-LAST:event_tarjetaCarnivoraMouseClicked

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Tablerodiseno().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel c_0_0;
    private javax.swing.JPanel c_0_1;
    private javax.swing.JPanel c_0_2;
    private javax.swing.JPanel c_0_3;
    private javax.swing.JPanel c_0_4;
    private javax.swing.JPanel c_0_5;
    private javax.swing.JPanel c_0_6;
    private javax.swing.JPanel c_0_7;
    private javax.swing.JPanel c_0_8;
    private javax.swing.JPanel c_1_0;
    private javax.swing.JPanel c_1_1;
    private javax.swing.JPanel c_1_2;
    private javax.swing.JPanel c_1_3;
    private javax.swing.JPanel c_1_4;
    private javax.swing.JPanel c_1_5;
    private javax.swing.JPanel c_1_6;
    private javax.swing.JPanel c_1_7;
    private javax.swing.JPanel c_1_8;
    private javax.swing.JPanel c_2_0;
    private javax.swing.JPanel c_2_1;
    private javax.swing.JPanel c_2_2;
    private javax.swing.JPanel c_2_3;
    private javax.swing.JPanel c_2_4;
    private javax.swing.JPanel c_2_5;
    private javax.swing.JPanel c_2_6;
    private javax.swing.JPanel c_2_7;
    private javax.swing.JPanel c_2_8;
    private javax.swing.JPanel c_3_0;
    private javax.swing.JPanel c_3_1;
    private javax.swing.JPanel c_3_2;
    private javax.swing.JPanel c_3_3;
    private javax.swing.JPanel c_3_4;
    private javax.swing.JPanel c_3_5;
    private javax.swing.JPanel c_3_6;
    private javax.swing.JPanel c_3_7;
    private javax.swing.JPanel c_3_8;
    private javax.swing.JPanel c_4_0;
    private javax.swing.JPanel c_4_1;
    private javax.swing.JPanel c_4_2;
    private javax.swing.JPanel c_4_3;
    private javax.swing.JPanel c_4_4;
    private javax.swing.JPanel c_4_5;
    private javax.swing.JPanel c_4_6;
    private javax.swing.JPanel c_4_7;
    private javax.swing.JPanel c_4_8;
    private javax.swing.JLabel imagenFondo;
    private javax.swing.JLabel inventario;
    private javax.swing.JLabel tarjetaCarnivora;
    private javax.swing.JLabel tarjetaGirasol;
    private javax.swing.JLabel tarjetaLanzaguisantes;
    private javax.swing.JLabel tarjetaNuez;
    // End of variables declaration//GEN-END:variables
}
