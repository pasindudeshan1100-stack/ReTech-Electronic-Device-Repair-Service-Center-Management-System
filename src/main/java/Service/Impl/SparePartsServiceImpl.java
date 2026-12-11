package Service.Impl;

import Repository.SparePartsRepository;
import Service.SparePartsService;
import Util.HibernateUtil;
import dto.SparePartsDTO;
import org.hibernate.Session;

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
}
