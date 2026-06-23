package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CommandsPlatform {
    //filewriter din main
    private FileWriter fw;

    //constructor
    public CommandsPlatform(FileWriter fw) {
        this.fw = fw;
    }

    //comanda 1 (pt SERVER)
    public void addServer(List<String> params, int lineNumber) {
        try {
            //verificam daca lipseste adresa IP
            String ipAddress = params.get(2);
            if (ipAddress.isEmpty()) {
                //aruncam exceptia pt IP
               throw new MissingIpAddressException();
            }
            //verificam daca lipseste ownerName sau ownerRole
            String ownerName = params.get(9);
            String ownerRole = params.get(10);
            if (ownerName.isEmpty() || ownerRole.isEmpty()) {
                //aruncam exceptia pentru user
                throw new UserException();
            }
            //verificam daca lipseste numele tarii
            String countryName = params.get(4);
            if (countryName.isEmpty()) {
                //aruncam exceptia pt locatie
                throw new LocationException();
            }

            //status server
            ServerStatus status;
            status = ServerStatus.valueOf(params.get(3).trim().toUpperCase());
            //altfel, daca nu avem exceptie, scriem in out
            fw.write("ADD SERVER: " + ipAddress + ": " + status + "\n");

            //cream un nou server
            Server server = new Server(ipAddress, null, null, null, status, null, null, null);
            //il adaugam in baza de date
            Database.getInstance().addServer(server);
        } catch(Exception e) {
            //pentru eroare, scriem in out
            try {
                fw.write("ADD SERVER: " + e.getMessage() + " ## line no: " + lineNumber + "\n");
            } catch (IOException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    //comanda 1 (pt GROUP)
    public void addGroup(List<String> params, int lineNumber) {
        //lista de servere
        List<Server>  servers = new ArrayList<>(Database.getInstance().getServers());
        try {
            //pt lipsa IP ului in params
            if(params.size() < 2) {
                throw new MissingIpAddressException();
            }
            //verificam daca lipseste adresa IP
            String ipAddress = params.get(1);
            if (ipAddress.isEmpty()) {
                //arunca exceptia pt IP
                throw new MissingIpAddressException();
            }

            //atlfel, daca nu avem exceptie, cream grupul pe baza ipAddress
            //serverul target
            Server targetServer = null;
            //cautam serverul cu acelasi ipAddress
            for (int i = 0; i < servers.size(); i++) {
                //daca am gasit serverul cu acelasi IP
                if(servers.get(i).getIpAddress().equals(ipAddress)) {
                    //retinem serverul
                    targetServer = servers.get(i);
                    break;
                }
            }
            //cream grupul
            ResourceGroup group = new ResourceGroup(ipAddress, targetServer);
            //il adaugam in baza de date
            Database.getInstance().addResourceGroup(group);
            //scriem in out
            fw.write("ADD GROUP: " + ipAddress + "\n");
        } catch (Exception e) {
            //pentru eroare, scriem in out
            try {
                fw.write("ADD GROUP: " + e.getMessage() + " ## line no: " + lineNumber + "\n");
            } catch (IOException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
    //comanda 2
    public void findGroup(List<String> params, int lineNumber) {
        //lista de resourceGroups
        List<ResourceGroup> resourceGroups =  new ArrayList<>(Database.getInstance().getResourceGroups());

        try {
            //pt lipsa IP ului in params
            if (params.size() < 2) {
                throw new MissingIpAddressException();
            }
            //verificam daca lipseste adresa IP
            String ipAddress = params.get(1);
            if (ipAddress.isEmpty()) {
                //arunca exceptia pt IP
                throw new MissingIpAddressException();
            }

            //flag ca sa vedem daca am gasit
            Boolean found = false;
            //daca nu avem exceptie, cautam grupul in Database
            for (int i = 0; i < resourceGroups.size(); i++) {
                //verificam daca gasim grupul cu IP ul dat in lista
                if (resourceGroups.get(i).getIpAddress().equals(ipAddress)) {
                    //daca am gasit grupul marcam flag ul true
                    found = true;
                    break;
                }
            }

            //scriem in out
            //daca nu l am gasit
            if (found == false) {
                fw.write("FIND GROUP: Group not found: ipAddress = " + ipAddress + "\n");
            }
            //daca am gasit
            else if (found == true) {
                fw.write("FIND GROUP: " + ipAddress + "\n");
            }
        } catch (Exception e) {
            //pentru eroare, scriem in out
            try {
                fw.write("FIND GROUP: " + e.getMessage() + " ## line no: " + lineNumber + "\n");
            } catch (IOException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
    //comanda 3
    public void removeGroup(List<String> params, int lineNumber) {
        //lista de resourceGroups
        List<ResourceGroup> resourceGroups =  new ArrayList<>(Database.getInstance().getResourceGroups());

        try {
            //pt lipsa IP ului in params
            if (params.size() < 2) {
                throw new MissingIpAddressException();
            }
            //verificam daca lipseste adresa IP
            String ipAddress = params.get(1);
            if (ipAddress.isEmpty()) {
                //arunca exceptia pt IP
                throw new MissingIpAddressException();
            }

            //flag ca sa vedem daca am gasit
            Boolean found = false;
            //grupul care trebuie sters din baza de date
            ResourceGroup groupDelete = null;
            //daca nu avem exceptie, cautam grupul in Database
            for (int i = 0; i < resourceGroups.size(); i++) {
                //verificam daca gasim grupul cu IP ul dat in lista
                if (resourceGroups.get(i).getIpAddress().equals(ipAddress)) {
                    //daca am gasit grupul marcam flag ul true
                    found = true;
                    //retinem grupul ca sa il stergem din Database
                    groupDelete = resourceGroups.get(i);
                    break;
                }
            }

            //scriem in out
            //daca nu l am gasit
            if (found == false) {
                fw.write("REMOVE GROUP: Group not found: ipAddress = " + ipAddress + "\n");
            }
            //daca am gasit
            else if (found == true) {
                //stergem grupul din Database
                Database.getInstance().getResourceGroups().remove(groupDelete);
                fw.write("REMOVE GROUP: " + ipAddress + "\n");
            }
        } catch (Exception e) {
            //pentru eroare, scriem in out
            try {
                fw.write("REMOVE GROUP: " + e.getMessage() + " ## line no: " + lineNumber + "\n");
            } catch (IOException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
    //comanda 4 (cu Factory Method)
    public void addMember(List<String> params, int lineNumber) {
        //lista de resourceGroups
        List<ResourceGroup> resourceGroups =  new ArrayList<>(Database.getInstance().getResourceGroups());
        ResourceGroup targetResourceGroup = null;

        try {
            //pt lipsa IP ului in params
            if (params.size() < 2) {
                throw new MissingIpAddressException();
            }
            //verificam daca lipseste adresa IP
            String ipAddress = params.get(1);
            if (ipAddress.isEmpty()) {
                //arunca exceptia pt IP
                throw new MissingIpAddressException();
            }

            //flag ca sa vedem daca am gasit
            boolean found = false;
            //daca nu avem exceptie, cautam grupul target in Database
            for (int i = 0; i < resourceGroups.size(); i++) {
                //verificam daca gasim grupul target cu IP ul dat in lista
                if (resourceGroups.get(i).getIpAddress().equals(ipAddress)) {
                    //daca am gasit grupul target in baza de date
                    found = true;
                    //salvam grupul target
                    targetResourceGroup = resourceGroups.get(i);
                    break;
                }
            }

            //datele user ului si verificari pt numarul de parametri
            String userName = "";
            String userRole = "";
            String email = "";
            String department = "";
            String clearanceLevel = "";
            if (params.size() >= 3) {
                userName = params.get(2);
            }
            if (params.size() >= 4) {
                userRole = params.get(3);
            }
            if (params.size() >= 5) {
                email = params.get(4);
            }
            if (params.size() >= 6) {
                department = params.get(5);
            }
            if (params.size() >= 7) {
                clearanceLevel = params.get(6);
            }

            //cream user cu factory method
            Factory factory =  new Factory();
            User user = factory.userCreate(userName, userRole, email, department, clearanceLevel);

            //adaugam membrul in grup
            targetResourceGroup.addMember(user);
            fw.write("ADD MEMBER: " + ipAddress + ": name = " + userName + " && role = " + userRole + "\n");
        } catch (Exception e) {
            //pentru eroare, scriem in out
            try {
                fw.write("ADD MEMBER: " + e.getMessage() + " ## line no: " + lineNumber + "\n");
            } catch (IOException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
    //comanda 5
    public void findMember(List<String> params, int lineNumber) {
        //lista de resourceGroups
        List<ResourceGroup> resourceGroups =  new ArrayList<>(Database.getInstance().getResourceGroups());
        ResourceGroup targetResourceGroup = null;

        try {
            //pt lipsa IP ului in params
            if (params.size() < 2) {
                throw new MissingIpAddressException();
            }
            //verificam daca lipseste adresa IP
            String ipAddress = params.get(1);
            if (ipAddress.isEmpty()) {
                //arunca exceptia pt IP
                throw new MissingIpAddressException();
            }

            //flag ca sa vedem daca am gasit
            boolean found = false;
            //daca nu avem exceptie, cautam grupul target in Database
            for (int i = 0; i < resourceGroups.size(); i++) {
                //verificam daca gasim grupul target cu IP ul dat in lista
                if (resourceGroups.get(i).getIpAddress().equals(ipAddress)) {
                    //daca am gasit grupul target in baza de date
                    found = true;
                    //salvam grupul target
                    targetResourceGroup = resourceGroups.get(i);
                    break;
                }
            }

            //daca nu am gasit grupul in Database
            if (found == false) {
                fw.write("FIND MEMBER: Group not found: ipAddress = " + ipAddress + "\n");
                return;
            }

            //datele user ului si verificari pt numarul de parametri
            String userName = "";
            String userRole = "";

            if (params.size() >= 3) {
                userName = params.get(2);
            }
            if (params.size() >= 4) {
                userRole = params.get(3);
            }
            //verificam daca userName sau userRole sunt empty
            if (userName.isEmpty() || userRole.isEmpty()) {
                //aruncam exceptie pt User
                throw new UserException();
            }

            //flag ca sa vedem daca am gasit membrul in grup
            boolean foundMember = false;
            //lista de membri
            List<User> members = targetResourceGroup.getMembers();
            //cautam membrul in grup
            for (int i = 0; i < members.size(); i++) {
                //daca userName si userRole corespund membrului curent
                if (members.get(i).getName().equals(userName) && members.get(i).getRole().equals(userRole)) {
                    //marcam flag ul true
                    foundMember = true;
                    break;
                }
            }
            //scriem in out
            //daca nu am gasit membrul
            if (foundMember == false) {
                fw.write("FIND MEMBER: Member not found: ipAddress = " + ipAddress + ": name = " + userName + " && role = " + userRole + "\n");
            }
            //daca l am gasit
            else if (foundMember == true) {
                fw.write("FIND MEMBER: " + ipAddress + ": name = " + userName + " && role = " + userRole + "\n");
            }

        } catch (Exception e) {
            //pentru eroare, scriem in out
            try {
                fw.write("FIND MEMBER: " + e.getMessage() + " ## line no: " + lineNumber + "\n");
            } catch (IOException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
    //comanda 6
    public void removeMember(List<String> params, int lineNumber) {
        //lista de resourceGroups
        List<ResourceGroup> resourceGroups =  new ArrayList<>(Database.getInstance().getResourceGroups());
        ResourceGroup targetResourceGroup = null;

        try {
            //pt lipsa IP ului in params
            if (params.size() < 2) {
                throw new MissingIpAddressException();
            }
            //verificam daca lipseste adresa IP
            String ipAddress = params.get(1);
            if (ipAddress.isEmpty()) {
                //arunca exceptia pt IP
                throw new MissingIpAddressException();
            }

            //flag ca sa vedem daca am gasit
            boolean found = false;
            //daca nu avem exceptie, cautam grupul target in Database
            for (int i = 0; i < resourceGroups.size(); i++) {
                //verificam daca gasim grupul target cu IP ul dat in lista
                if (resourceGroups.get(i).getIpAddress().equals(ipAddress)) {
                    //daca am gasit grupul target in baza de date
                    found = true;
                    //salvam grupul target
                    targetResourceGroup = resourceGroups.get(i);
                    break;
                }
            }

            //daca nu am gasit grupul in Database
            if (found == false) {
                fw.write("REMOVE MEMBER: Group not found: ipAddress = " + ipAddress + "\n");
                return;
            }

            //datele user ului si verificari pt numarul de parametri
            String userName = "";
            String userRole = "";

            if (params.size() >= 3) {
                userName = params.get(2);
            }
            if (params.size() >= 4) {
                userRole = params.get(3);
            }
            //verificam daca userName sau userRole sunt empty
            if (userName.isEmpty() || userRole.isEmpty()) {
                //aruncam exceptie pt User
                throw new UserException();
            }

            //flag ca sa vedem daca am gasit membrul in grup
            boolean foundMember = false;
            //membrul pe care trebuie sa l stergem
            User memberDelete = null;
            //lista de membri
            List<User> members = targetResourceGroup.getMembers();
            //cautam membrul in grup
            for (int i = 0; i < members.size(); i++) {
                //daca userName si userRole corespund membrului curent
                if (members.get(i).getName().equals(userName) && members.get(i).getRole().equals(userRole)) {
                    //marcam flag ul true
                    foundMember = true;
                    //retinem membrul pe care trebuie sa l stergem
                    memberDelete = members.get(i);
                    break;
                }
            }
            //scriem in out
            //daca nu am gasit membrul
            if (foundMember == false) {
                fw.write("REMOVE MEMBER: Member not found: ipAddress = " + ipAddress + ": name = " + userName + " && role = " + userRole + "\n");
            }
            //daca l am gasit
            else if (foundMember == true) {
                //stergem membrul
                targetResourceGroup.removeMember(memberDelete);
                fw.write("REMOVE MEMBER: " + ipAddress + ": name = " + userName + " && role = " + userRole + "\n");
            }

        } catch (Exception e) {
            //pentru eroare, scriem in out
            try {
                fw.write("REMOVE MEMBER: " + e.getMessage() + " ## line no: " + lineNumber + "\n");
            } catch (IOException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    //comanda 1 (pt LISTENER)
    public void addEvent(List<String> params, int lineNumber) {
        //lista de servere
        List<Server> servers =  new ArrayList<>(Database.getInstance().getServers());

        try {
            //pt lipsa IP ului in params
            if (params.size() < 2) {
                throw new MissingIpAddressException();
            }
            //verificam daca lipseste adresa IP
            String ipAddress = params.get(3);
            if (ipAddress.isEmpty()) {
                //arunca exceptia pt IP
                throw new MissingIpAddressException();
            }
            //tipul de alerta
            AlertType alertType = AlertType.valueOf(params.get(1).trim());
            //severitatea
            Severity severity = Severity.valueOf(params.get(2).trim());
            //mesajul
            String message = params.get(4);
            //cream alerta
            Alert alert = new Alert(alertType, severity, message, ipAddress);
            //o adaugam in baza de date
            Database.getInstance().addAlert(alert);

            //serverul target
            Server targetServer = null;
            //iteram prin lista de servere ca sa gasim serverul target
            for (int i = 0; i <servers.size(); i++) {
                //daca serverul curent are adresa IP corespunzatoare
                if (servers.get(i).getIpAddress().equals(ipAddress)) {
                    //salvam serverul
                    targetServer = servers.get(i);
                    break;
                }
            }

            //serverul notif observerul care este grupul
            targetServer.setLastAlert(alert);
            //scriem in out
            fw.write("ADD EVENT: " + ipAddress + ": type = " + alertType + " && severity = " + severity + " && message = " + message + "\n");
        } catch (Exception e) {
            //pentru eroare, scriem in out
            try {
                fw.write("ADD EVENT: " + e.getMessage() + " ## line no: " + lineNumber + "\n");
            } catch (IOException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
}
