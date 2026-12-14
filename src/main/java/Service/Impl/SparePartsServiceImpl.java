package Service.Impl;

import Repository.SparePartsRepository;
import Service.SparePartsService;
import Util.HibernateUtil;
import dto.SparePartsDTO;
import entity.SparePartsEntity;
import org.hibernate.Session;

import java.util.ArrayList;
import java.util.List;

public class SparePartsServiceImpl implements SparePartsService {

    SparePartsRepository repository=new SparePartsRepository();
    @Override
    public boolean addSpareParts(SparePartsDTO sparePartsDTO) {
        return repository.addSparePart(sparePartsDTO);
    }

    @Override
    public String generateId() {
        int lastNumber= repository.getLastNumber();
        return String.format("SP%03d",lastNumber+1);
    }

    @Override
    public List<String> getAllCategory() {
        return repository.getAllCategory();
    }

    @Override
    public List<SparePartsDTO> getAllSparePartsDetails() {
        List<SparePartsEntity> sparePartsEntityList=repository.getAllSpareDetails();
        ArrayList<SparePartsDTO> spareParts=new ArrayList<>();
        sparePartsEntityList.forEach( sparePartsEntity -> {

            SparePartsDTO sparePartsDTO=new SparePartsDTO();
            sparePartsDTO.setPartName(sparePartsEntity.getPartName());
            sparePartsDTO.setPartId(sparePartsEntity.getPartId());
            sparePartsDTO.setCompatibleDevice(sparePartsEntity.getCompatibleDevice());
            sparePartsDTO.setCategory(sparePartsEntity.getCategory());
            sparePartsDTO.setUnitPrice(Double.valueOf(sparePartsEntity.getUnitPrice().replace(",", "")));
            sparePartsDTO.setStockQuantity(Integer.valueOf(sparePartsEntity.getStockQuantity()));
            sparePartsDTO.setMinimumStockLevel(Integer.valueOf(sparePartsEntity.getMinimumStockLevel()));

            spareParts.add(sparePartsDTO);
                }

                );

        return spareParts;
    }
}
