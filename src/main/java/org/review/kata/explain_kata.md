코드 카타(Code Kata)는 개발자들이 반복적인 연습을 통해 코딩 실력을 향상시키기 위한 일종의 훈련입니다. 
일반적으로 간단하지만 다양한 풀이 방법이 있는 문제들을 여러 번 풀면서, 코드의 효율성, 가독성, 그리고 유지보수성을 개선하는 것을 목표로 합니다.

코딩 카타는 동일한 문제를 여러 번 반복해서 푸는 과정에서 자신만의 해결 방법을 찾고, 이를 개선하고 최적화하는 것을 목표로 합니다. 
이를 통해 단순히 문제를 푸는 것에서 그치지 않고, 코드의 가독성과 효율성, 유지보수성을 높이는 연습을 하게 됩니다. 
또한, 반복적인 훈련을 통해 자연스럽게 더 나은 코드를 작성하는 습관을 형성하고, 문제 해결 능력을 체계적으로 발전시킬 수 있습니다.

이 과정에서는 다양한 접근 방식을 시도해보고, 그 중 어떤 방법이 가장 적합한지, 
또는 더 나은 방법이 있는지를 고민하게 됩니다. 이를 통해 개발자로서의 실력을 점진적으로 향상시키고, 
더 나은 코드 작성 능력을 갖추게 되는 것이죠.

아래와 같은 문제가 있다고 해봅시다.
이때, 이 문제가 어떤 문제였고 어떻게 풀었는지 설명을 적습니다.
더해서 풀이 코드를 반복해서 적어나가며 훈련합니다.
코드는 테스트코드와 같이 적고 TDD를 적용합니다.
테스트 코드와 본 코드를 작성하여 풀이를 완료하고 나면 주석 처리 되어있는 풀이완료 표시에 체크를 합니다.
누적완료횟수와 완료한 일자를 `_`로 구분하여 기입합니다. e.g. `Kata log : ["1_240816", "2_240817"]`
풀이 코드를 적고 동작이 완료되면 class를 나타내는 코드를 제외한 나머지 모두를 지웁니다.

kata 의 대상이 되는 문제들은 EPI, 자바 알고리즘 인터뷰, LeetCode 150제 입니다.
kata를 진행할 때는 자동완성 기능을 일절 사용하지 않습니다. 모든 코드는 손으로 직접 타이핑하여 적습니다.
하루 30분씩 꾸준히 진행합니다.

```java
package org.study.parksangkhil;

/**
 * Kata log : ["1_240816", "2_240817"]
 */

import java.util.*;

public class Combinations {
    // Todo: 이 아래로 전부 지웁니다. (class의 브라켓 형식은 유지합니다.)
    public void dfs(List<List<Integer>> results, LinkedList<Integer> elements, int n, int start, int k) {
        if (k == 0) {
            results.add(new ArrayList<>(elements));
            return;
        }

        for (int i = start; i <= n; i++) {
            elements.add(i);
            dfs(results, elements, n, i + 1, k - 1);
            // 마지막 요소를 지우기 위해 elements를 LinkedList로 선언함
            elements.removeLast();
        }
    }


    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> results = new ArrayList<>();

        dfs(results, new LinkedList<>(), n, 1, k);

        return results;
    }
    // Todo: 여기까지 삭제
}
```