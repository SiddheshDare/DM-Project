import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

/**
 * Represents a data cube for OLAP operations
 */
public class Cuboid {
    List<JoinedRecord> joinedRecords;
    private Map<String, DimensionTable> dimensionTables;
    private FactTable factTable;
    
    public Cuboid(FactTable factTable, Map<String, DimensionTable> dimensions) {
        this.joinedRecords = new ArrayList<>();
        this.dimensionTables = dimensions;
        this.factTable = factTable;
        for (int i = 0; i < factTable.size(); i++) {
            joinedRecords.add(new JoinedRecord(
                factTable.getOrdId(i),
                factTable.getProdId(i),
                factTable.getShipId(i),
                factTable.getCustId(i),
                i,
                factTable,
                dimensions
            ));
        }
    }
    
    public FactTable getFactTable() {
        return factTable;
    }
    
    public Map<String, DimensionTable> getDimensionTables() {
        return dimensionTables;
    }
    
    public List<JoinedRecord> filter(Predicate<JoinedRecord> predicate) {
        return joinedRecords.stream()
            .filter(predicate)
            .collect(Collectors.toList());
    }
    
}
