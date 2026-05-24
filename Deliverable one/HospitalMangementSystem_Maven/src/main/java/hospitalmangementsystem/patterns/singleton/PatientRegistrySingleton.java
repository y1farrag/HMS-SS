package hospitalmangementsystem.patterns.singleton;

import hospitalmangementsystem.dao.PatientDAO;
import hospitalmangementsystem.domain.Patient;

import java.util.HashMap;
import java.util.Map;

public final class PatientRegistrySingleton {
    private static volatile PatientRegistrySingleton instance;

    private final PatientDAO patientDAO;
    private final Map<String, Patient> cache;

    private PatientRegistrySingleton(PatientDAO patientDAO) {
        if (patientDAO == null) {
            throw new IllegalArgumentException("patientDAO is required");
        }
        this.patientDAO = patientDAO;
        this.cache = new HashMap<>();
    }

    public static PatientRegistrySingleton getInstance(PatientDAO patientDAO) {
        if (instance == null) {
            synchronized (PatientRegistrySingleton.class) {
                if (instance == null) {
                    instance = new PatientRegistrySingleton(patientDAO);
                }
            }
        }
        return instance;
    }

    public static PatientRegistrySingleton getInstance() {
        PatientRegistrySingleton local = instance;
        if (local == null) {
            throw new IllegalStateException("PatientRegistrySingleton is not initialized. Call getInstance(patientDAO) first.");
        }
        return local;
    }

    public Patient findByNationalId(String nationalId) {
        if (nationalId == null) {
            return null;
        }
        String key = nationalId.trim();
        if (key.isEmpty()) {
            return null;
        }

        Patient cached = cache.get(key);
        if (cached != null) {
            return cached;
        }

        Patient found = patientDAO.findByNationalId(key);
        if (found != null) {
            cache.put(key, found);
        }
        return found;
    }

    public boolean saveOrUpdate(Patient patient) {
        boolean ok = patientDAO.saveOrUpdate(patient);
        if (ok && patient != null && patient.getNationalId() != null) {
            String key = patient.getNationalId().trim();
            if (!key.isEmpty()) {
                cache.put(key, patient);
            }
        }
        return ok;
    }

    public int count() {
        return patientDAO.count();
    }
}
