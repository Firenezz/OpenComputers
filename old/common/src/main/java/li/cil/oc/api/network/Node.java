package li.cil.oc.api.network;

public interface Node {
    Visibility reachability();

    String address();

    Network network();

    boolean isNeighborOf(Node other);

    boolean canBeReachedFrom(Node other);

    Iterable<Node> neighbors();

    Iterable<Node> reachableNodes();

    void connect(Node node);

    void disconnect(Node node);

    void remove();

    void sendToAddress(String target, String name, Object... data);

    void sendToNeighbors(String name, Object... data);

    void sendToReachable(String name, Object... data);

    void sendToVisible(String name, Object... data);
}
