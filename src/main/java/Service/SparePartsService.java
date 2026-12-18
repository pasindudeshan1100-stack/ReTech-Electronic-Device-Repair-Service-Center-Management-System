package Service;

import dto.SparePartsDTO;
import entity.SparePartsEntity;

import java.util.List;

public interface SparePartsService {
    boolean addSpareParts(SparePartsDTO sparePartsDTO);
    String generateId();
    List<String> getAllCategory();
    List<SparePartsDTO> getAllSparePartsDetails();
}
