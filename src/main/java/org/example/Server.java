package org.example;

//Server este subiectul

public class Server {
    //campuri obligatorii
    private String ipAddress;
    private Location location;
    private User owner;
    //campuri optionale
    private String hostName;
    private ServerStatus status;
    private Integer cpuCores;
    private Integer ramGb;
    private Integer storageGb;

    //ultima alerta care este starea
    private Alert lastAlert;
    //observatorul care este ResourceGroup
    public ResourceGroup observer;

    //constructor cu parametri
    public Server(String ipAddress, Location location, User owner, String hostName, ServerStatus status, Integer cpuCores, Integer ramGb, Integer storageGb) {
        this.ipAddress = ipAddress;
        this.location = location;
        this.owner = owner;
        this.hostName = hostName;
        this.status = status;
        this.cpuCores = cpuCores;
        this.ramGb = ramGb;
        this.storageGb = storageGb;
    }

    //getter pt IP
    public String getIpAddress() {
        return ipAddress;
    }

    //getter pt lastAlert
    public Alert getLastAlert() {
        return lastAlert;
    }
    //setam ultima alerta
    public void setLastAlert(Alert lastAlert) {
        this.lastAlert = lastAlert;
        notifObserver();
    }
    //atasam observerul de subiect
    public void attach(ResourceGroup observer) {
        this.observer = observer;
    }
    //notificam observatorul
    public void notifObserver() {
        observer.update();
    }

}
