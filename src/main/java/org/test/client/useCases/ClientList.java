package org.test.client.useCases;

import org.test.client.models.Client;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ClientList {

    private static final List<Client> clients = new ArrayList<>();

    public ClientList() {}

    public void add(Client client) {
        boolean exists = clients.stream().anyMatch(client1 -> Objects.equals(client1.getId(), client.getId()));
        if (exists) return;
        clients.add(client);
    }

    public Client getClientById(String id) {
        return clients.stream().filter(client1 -> Objects.equals(client1.getId(), id)).findFirst().orElse(null);
    }

    public static List<Client> getClients() {
        return clients;
    }
}
