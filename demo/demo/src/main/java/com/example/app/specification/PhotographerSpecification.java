package com.example.app.specification;

import com.example.app.entity.PhotographerProfile;
import org.springframework.data.jpa.domain.Specification;

public class PhotographerSpecification {

    public static Specification<PhotographerProfile> byFilters(
            String city,
            Double price,
            String service
    ) {

        return (root, query, cb) -> {

            var predicate = cb.conjunction();

            if (city != null) {
                predicate = cb.and(
                        predicate,
                        cb.equal(
                                cb.lower(root.get("city")),
                                city.toLowerCase()
                        )
                );
            }

            if (price != null) {
                predicate = cb.and(
                        predicate,
                        cb.lessThanOrEqualTo(root.get("price"), price)
                );
            }

            if (service != null) {
                predicate = cb.and(
                        predicate,
                        cb.isMember(service, root.get("services"))
                );
            }

            return predicate;
        };
    }
}