package io.kestra.plugin.templates;

import io.kestra.core.junit.annotations.ExecuteFlow;
import io.kestra.core.junit.annotations.KestraTest;
import io.kestra.core.models.executions.Execution;
import io.kestra.core.models.executions.TaskRun;
import io.kestra.core.services.TaskOutputService;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

/**
 * Starts an embedded Kestra runner and executes the example flow.
 */
@KestraTest(startRunner = true)
class ExampleRunnerTest {

    @Inject
    private TaskOutputService taskOutputService;

    @Test
    @ExecuteFlow("flows/example.yaml")
    @SuppressWarnings("unchecked")
    void flow(Execution execution) throws Exception {
        assertThat(execution.getTaskRunList(), hasSize(3));

        TaskRun finalTaskRun = execution
            .findTaskRunsByTaskId("flow-id")
            .getFirst();

        Map<String, Object> outputs =
            taskOutputService.getOutputs(finalTaskRun);

        Map<String, Object> child =
            (Map<String, Object>) outputs.get("child");

        assertThat(child.get("value"), is("task-id"));
    }
}