package com.wonder.stats;

import com.wonder.enums.OrderingStatus;
import com.wonder.ordering.OrderingService;
import com.wonder.system.Result;
import com.wonder.system.StatusCode;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

import static com.wonder.util.Global.ADMIN;

@RestController
@RequestMapping("/stats")
@RequiredArgsConstructor
@Secured({ADMIN})
public class StatsController {

    private final OrderingService orderingService;

    @GetMapping("/orderingStatuses")
    public Result orderingStatuses() {
        Map<String, List<?>> res = new HashMap<>();

        List<String> names = new ArrayList<>();
        List<Integer> values = new ArrayList<>();

        List<OrderingStatus> statuses = List.of(OrderingStatus.values());

        for (OrderingStatus status : statuses) {
            names.add(status.getName());
            values.add(orderingService.findAllByStatus(status).size());
        }

        res.put("names", names);
        res.put("values", values);

        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Stats Ordering Statuses",
                Collections.unmodifiableMap(res)
        );
    }

    @GetMapping("/orderingsDoneReject")
    public Result orderingsDoneReject() {
        Map<String, List<?>> res = new HashMap<>();

        List<String> names = new ArrayList<>();
        List<Integer> values = new ArrayList<>();

        names.add(OrderingStatus.DONE.getName());
        values.add(orderingService.findAllByStatus(OrderingStatus.DONE).size());
        names.add(OrderingStatus.REJECT.getName());
        values.add(orderingService.findAllByStatus(OrderingStatus.REJECT).size());

        res.put("names", names);
        res.put("values", values);

        return new Result(
                true,
                StatusCode.SUCCESS,
                "Success Stats Orderings Done Reject",
                Collections.unmodifiableMap(res)
        );
    }

}
