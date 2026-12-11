import org.junit.jupiter.api.Test;
import ru.leti.wise.task.graph.util.FileLoader;

import java.io.FileNotFoundException;

import static org.assertj.core.api.Assertions.assertThat;

public class SearchKConnectivityTest {
    private final SearchKConnectivity characteristic = new SearchKConnectivity();

    @Test
    public void testK5Graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/K5.json");
        assertThat(characteristic.run(graph)).isEqualTo(4);
    }

    @Test
    public void test_C5_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/C5.json");
        assertThat(characteristic.run(graph)).isEqualTo(2);
    }

    @Test
    public void test_K1_4_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/K1_4.json");
        assertThat(characteristic.run(graph)).isEqualTo(1);
    }

    @Test
    public void test_without_connection_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/without_connection.json");
        assertThat(characteristic.run(graph)).isEqualTo(0);
    }

    @Test
    public void test_C8_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/C8.json");
        assertThat(characteristic.run(graph)).isEqualTo(2);
    }

    @Test
    public void test_K3_3_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/K3_3.json");
        assertThat(characteristic.run(graph)).isEqualTo(3);
    }

    @Test
    public void test_P5_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/P5.json");
        assertThat(characteristic.run(graph)).isEqualTo(1);
    }


}
