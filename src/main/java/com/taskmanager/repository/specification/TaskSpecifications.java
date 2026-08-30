package com.taskmanager.repository.specification;

import com.taskmanager.entity.Priority;
import com.taskmanager.entity.Task;
import com.taskmanager.entity.TaskStatus;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskSpecifications {

    public static Specification<Task> withFilters(
            String keyword,
            TaskStatus status,
            Priority priority,
            Long assigneeId,
            Long projectId,
            Long teamId,
            LocalDate dueDateFrom,
            LocalDate dueDateTo) {

        return (root, query, cb) -> {
            List<org.springframework.data.jpa.domain.Specification<Task>> specifications = new ArrayList<>();

            if (keyword != null && !keyword.isEmpty()) {
                specifications.add(withKeyword(keyword));
            }
            if (status != null) {
                specifications.add(withStatus(status));
            }
            if (priority != null) {
                specifications.add(withPriority(priority));
            }
            if (assigneeId != null) {
                specifications.add(withAssignee(assigneeId));
            }
            if (projectId != null) {
                specifications.add(withProject(projectId));
            }
            if (teamId != null) {
                specifications.add(withTeam(teamId));
            }
            if (dueDateFrom != null && dueDateTo != null) {
                specifications.add(withDueDateRange(dueDateFrom, dueDateTo));
            }

            if (specifications.isEmpty()) {
                return cb.conjunction();
            }

            return specifications.stream()
                    .reduce(Specification.where(specifications.get(0)), Specification::and)
                    .toPredicate(root, query, cb);
        };
    }

    public static Specification<Task> withKeyword(String keyword) {
        return (root, query, cb) -> cb.or(
                cb.like(cb.lower(root.get("title")), "%" + keyword.toLowerCase() + "%"),
                cb.like(cb.lower(root.get("description")), "%" + keyword.toLowerCase() + "%")
        );
    }

    public static Specification<Task> withStatus(TaskStatus status) {
        return (root, query, cb) -> cb.equal(root.get("status"), status);
    }

    public static Specification<Task> withPriority(Priority priority) {
        return (root, query, cb) -> cb.equal(root.get("priority"), priority);
    }

    public static Specification<Task> withAssignee(Long assigneeId) {
        return (root, query, cb) -> cb.equal(root.get("assignedTo").get("id"), assigneeId);
    }

    public static Specification<Task> withProject(Long projectId) {
        return (root, query, cb) -> cb.equal(root.get("project").get("id"), projectId);
    }

    public static Specification<Task> withTeam(Long teamId) {
        return (root, query, cb) -> cb.equal(root.get("project").get("team").get("id"), teamId);
    }

    public static Specification<Task> withDueDateRange(LocalDate from, LocalDate to) {
        return (root, query, cb) -> cb.between(root.get("dueDate"), from, to);
    }
}
