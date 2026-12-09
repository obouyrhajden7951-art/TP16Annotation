package com.example.annotations;

public class ServiceDemo {

    // Cette méthode sera chronométrée grâce à @Loggable
    @Loggable(prefix = "PERF")
    public void traitementLong() throws InterruptedException {
        System.out.println("Traitement en cours...");
        Thread.sleep(500); // Simule 500 ms de travail
    }

    // Cette méthode n'est pas annotée : exécutée sans journalisation
    public void traitementRapide() {
        System.out.println("Traitement rapide");
    }

    public static void main(String[] args) throws Exception {
        ServiceDemo service = new ServiceDemo();

        // Passe par le proxy : journalisation automatique
        LoggerProxy.invoquer(service, "traitementLong");

        // Pas d'annotation : appel direct sans log
        LoggerProxy.invoquer(service, "traitementRapide");
    }
}