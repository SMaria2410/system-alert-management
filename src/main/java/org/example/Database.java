package org.example;

import java.util.HashSet;
import java.util.Set;

public class Database {
    //implementare cu Singleton
    //atribute
    private static Database instance;
    private Set<Server> servers = new HashSet<>();
    //grupuri de monitorizare
    private Set<ResourceGroup> resourceGroups =  new HashSet<>();
    private Set<Alert> alerts = new HashSet<>();

    //constructor
    private Database() {}

    //getter pt instanta
    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    //getter pt resourceGroups
    public Set<ResourceGroup> getResourceGroups() {
        return resourceGroups;
    }

    //getter pt servere
    public Set<Server> getServers() {
        return servers;
    }

    //metode
    public void addServer(Server server) {
        servers.add(server);
    }
    public void addServers(Set<Server> servers) {
        this.servers.addAll(servers);
    }
    public void addResourceGroup(ResourceGroup resourceGroup) {
        resourceGroups.add(resourceGroup);
    }
    public void addResourceGroups(Set<ResourceGroup> resourceGroups) {
        this.resourceGroups.addAll(resourceGroups);
    }
    public void addAlert(Alert alert) {
        alerts.add(alert);
    }
}
