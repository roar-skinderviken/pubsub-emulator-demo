package no.javatec.pubsubemulator.spock.pubsub.testinfra;

import com.google.api.gax.grpc.GrpcTransportChannel;
import com.google.api.gax.rpc.FixedTransportChannelProvider;
import com.google.api.gax.rpc.TransportChannelProvider;
import io.grpc.ManagedChannelBuilder;
import org.testcontainers.containers.PubSubEmulatorContainer;
import org.testcontainers.utility.DockerImageName;

public final class PubSubEmulator {
    private static PubSubEmulatorContainer pubSubEmulatorContainer;

    /*
     * In order to avoid the below error, keep TransportChannelProvider as a static field.
     * PubSubBeanFactory provides it as a @Singleton bean.
     *
     * io.grpc.internal.ManagedChannelOrphanWrapper$ManagedChannelReference cleanQueue
     * SEVERE: *~*~*~ Previous channel ManagedChannelImpl{logId=5, target=localhost:33090} was not shutdown properly!!! ~*~*~*
     * Make sure to call shutdown()/shutdownNow() and wait until awaitTermination() returns true.
     */
    private static TransportChannelProvider transportChannelProvider;

    private PubSubEmulator() {}

    public static void init() {
        if (pubSubEmulatorContainer == null) {
            pubSubEmulatorContainer = new PubSubEmulatorContainer(
                    DockerImageName.parse("gcr.io/google.com/cloudsdktool/cloud-sdk:emulators:427.0.0"));

            pubSubEmulatorContainer.start();

            System.setProperty("pubsub.emulator.host", pubSubEmulatorContainer.getEmulatorEndpoint());

            transportChannelProvider = FixedTransportChannelProvider.create(
                    GrpcTransportChannel.create(
                            ManagedChannelBuilder.forTarget(pubSubEmulatorContainer.getEmulatorEndpoint())
                                    .usePlaintext()
                                    .build()
                    )
            );
        }
    }

    public static PubSubEmulatorContainer getPubSubEmulatorContainer() {
        return pubSubEmulatorContainer;
    }

    public static TransportChannelProvider getTransportChannelProvider() {
        return transportChannelProvider;
    }
}
