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

    @Test
    public void test_W6_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/W6.json");
        assertThat(characteristic.run(graph)).isEqualTo(3);
    }

    @Test
    public void test_2_K4_with_bridge_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/2_K4_with_bridge.json");
        assertThat(characteristic.run(graph)).isEqualTo(1);
    }

    @Test
    public void test_4_K4_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/4_K4.json");
        assertThat(characteristic.run(graph)).isEqualTo(1);
    }

    @Test
    public void test_K2_4_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/K2_4.json");
        assertThat(characteristic.run(graph)).isEqualTo(2);
    }

    @Test
    public void test_square_with_d_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/square_with_d.json");
        assertThat(characteristic.run(graph)).isEqualTo(2);
    }

    @Test
    public void test_house_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/house.json");
        assertThat(characteristic.run(graph)).isEqualTo(2);
    }

    @Test
    public void test_dot_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/dot.json");
        assertThat(characteristic.run(graph)).isEqualTo(0);
    }

    @Test
    public void test_2v_1e_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/2v_1e.json");
        assertThat(characteristic.run(graph)).isEqualTo(1);
    }

    @Test
    public void test_K5_without_e_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/K5_without_e.json");
        assertThat(characteristic.run(graph)).isEqualTo(3);
    }

    @Test
    public void test_with_loop_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/with_loop.json");
        assertThat(characteristic.run(graph)).isEqualTo(2);
    }

    @Test
    public void test_Petersen_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/Petersen.json");
        assertThat(characteristic.run(graph)).isEqualTo(3);
    }

    @Test
    public void test_v_with_loops_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/v_with_loops.json");
        assertThat(characteristic.run(graph)).isEqualTo(0);
    }

    @Test
    public void test_Triangl_prism_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/Triangl_prism.json");
        assertThat(characteristic.run(graph)).isEqualTo(3);
    }

    @Test
    public void test_empty_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/empty.json");
        assertThat(characteristic.run(graph)).isEqualTo(0);
    }

    @Test
    public void test_K16_graph() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/K16.json");
        assertThat(characteristic.run(graph)).isEqualTo(15);
    }


}
