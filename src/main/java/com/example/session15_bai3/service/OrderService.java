package com.example.session15_bai3.service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    private static final List<String> ALLOWED_SORT_FIELDS = List.of("createdAt", "totalAmount");

    public Page<Order> getOrders(
            Long userId,
            int page,
            int size,
            String status,
            String sortBy,
            String direction
    ) {

        // 🧨 Bẫy 1: xử lý page âm
        if (page < 0) {
            page = 0;
        }

        // 🧨 Bẫy 2: sortBy không hợp lệ
        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            sortBy = "createdAt"; // default
        }

        // direction
        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Order> result;

        if (status == null || status.equalsIgnoreCase("ALL")) {
            result = orderRepository.findByUserId(userId, pageable);
        } else {
            OrderStatus orderStatus;
            try {
                orderStatus = OrderStatus.valueOf(status.toUpperCase());
            } catch (Exception e) {
                // fallback nếu status sai
                return orderRepository.findByUserId(userId, pageable);
            }
            result = orderRepository.findByUserIdAndStatus(userId, orderStatus, pageable);
        }

        // 🧨 Bẫy 1 (tiếp): page > totalPages
        if (page >= result.getTotalPages() && result.getTotalPages() > 0) {
            pageable = PageRequest.of(result.getTotalPages() - 1, size, sort);

            if (status == null || status.equalsIgnoreCase("ALL")) {
                result = orderRepository.findByUserId(userId, pageable);
            } else {
                result = orderRepository.findByUserIdAndStatus(
                        userId,
                        OrderStatus.valueOf(status.toUpperCase()),
                        pageable
                );
            }
        }

        return result;
    }
}