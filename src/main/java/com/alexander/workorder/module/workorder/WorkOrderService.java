package com.alexander.workorder.module.workorder;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class WorkOrderService {

    private final WorkOrderRepository repository;

    public WorkOrderService(WorkOrderRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<WorkOrder> getAll() {
        return repository.findAllByOrderByIdAsc();
    }

    @Transactional(readOnly = true)
    public WorkOrder getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Work Order " + id + " tidak ditemukan"));
    }

    @Transactional(readOnly = true)
    public List<WorkOrder> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return getAll();
        }
        return repository.searchByKeyword(keyword.trim());
    }

    @Transactional(readOnly = true)
    public String generateNextId() {
        int maxNum = 0;
        for (WorkOrder wo : repository.findAll()) {
            String id = wo.getId();
            if (id != null && id.startsWith("WO-")) {
                try {
                    int num = Integer.parseInt(id.substring(3));
                    if (num > maxNum) {
                        maxNum = num;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return String.format("WO-%03d", maxNum + 1);
    }

    @Transactional
    public WorkOrder create(WorkOrder request) {
        validateWorkOrder(request);
        if (request.getId() == null || request.getId().isBlank() || repository.existsById(request.getId())) {
            request.setId(generateNextId());
        }
        if (request.getStatus() == null || request.getStatus().isBlank()) {
            request.setStatus("Received");
        }
        return repository.save(request);
    }

    @Transactional
    public WorkOrder update(String id, WorkOrder request) {
        WorkOrder existing = getById(id);
        validateWorkOrder(request);
        existing.setPelanggan(request.getPelanggan().trim());
        existing.setBarang(request.getBarang().trim());
        existing.setStatus(request.getStatus().trim());
        existing.setBiaya(request.getBiaya());
        return repository.save(existing);
    }

    @Transactional
    public void delete(String id, String roleHeader) {
        if (roleHeader != null && !roleHeader.equalsIgnoreCase("ADMIN")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Akses ditolak: hanya ADMIN yang dapat menghapus Work Order");
        }
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Work Order " + id + " tidak ditemukan");
        }
        repository.deleteById(id);
    }

    private void validateWorkOrder(WorkOrder wo) {
        if (wo.getPelanggan() == null || wo.getPelanggan().isBlank()) {
            throw new IllegalArgumentException("Nama pelanggan wajib diisi");
        }
        if (wo.getBarang() == null || wo.getBarang().isBlank()) {
            throw new IllegalArgumentException("Nama barang wajib diisi");
        }
        if (wo.getBiaya() < 0) {
            throw new IllegalArgumentException("Biaya tidak boleh bernilai negatif");
        }
    }
}
