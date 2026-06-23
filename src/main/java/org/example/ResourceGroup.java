package org.example;

import java.util.ArrayList;
import java.util.List;

//ResourceGroup este Observatorul

public class ResourceGroup {
    //atribute
    private List<User> members = new ArrayList<>();
    private String ipAddress;
    //lista de alerte primite
    private List<Alert> alerts = new ArrayList<>();

    //serverul este Subiectul
    private Server server;

    //constructor cu parametri
    public ResourceGroup(String ipAddress, Server server) {
        this.ipAddress = ipAddress;
        this.server = server;
        if (server != null) {
            this.server.attach(this);
        }
    }
    //getter
    public String getIpAddress() {
        return ipAddress;
    }
    //setter
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    //adaugam un singur membru al grupului
    public void addMember(User user) {
        members.add(user);
    }
    //extragem lista de membri ai grupului
    public List<User> getMembers() {
        return members;
    }
    //eliminam un membru din grup
    public void removeMember(User user) {
        members.remove(user);
    }

    //pentru alerta
    public void update() {
        alerts.add(server.getLastAlert());
    }
}
