package visionneuse;

public class Main {

    public static void main(String[] args) {
        // Lance l'interface graphique dans le thread de répartition des événements de Swing (EDT)
        javax.swing.SwingUtilities.invokeLater(() -> new FenetreVisionneuse());
    }
}
