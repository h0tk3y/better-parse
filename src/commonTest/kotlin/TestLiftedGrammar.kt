import com.github.h0tk3y.betterParse.grammar.Grammar
import com.github.h0tk3y.betterParse.grammar.parseToEnd
import com.github.h0tk3y.betterParse.lexer.DefaultTokenizer
import com.github.h0tk3y.betterParse.lexer.TokenMatch
import com.github.h0tk3y.betterParse.lexer.regexToken
import com.github.h0tk3y.betterParse.parser.parseToEnd
import com.github.h0tk3y.betterParse.st.liftToSyntaxTreeGrammar
import com.github.h0tk3y.betterParse.st.liftToSyntaxTreeParser
import kotlin.test.Test
import kotlin.test.assertEquals

internal class TestLiftedGrammar {
    @Test
    fun keepsCustomTokenOrder() {
        val grammar = object : Grammar<TokenMatch>() {
            val identifier by regexToken("[a-z]+")
            val keyword by regexToken("if")
            override val tokenizer = DefaultTokenizer(listOf(keyword, identifier))
            override val rootParser = keyword
        }

        val expected = grammar.parseToEnd("if")
        val tree = grammar.liftToSyntaxTreeGrammar().parseToEnd("if")
        assertEquals(expected.type, tree.item.type)
    }

    @Test
    fun grammarAsParser() {
        val grammar = object : Grammar<TokenMatch>() {
            override val rootParser by regexToken("a")
        }
        val parser = grammar.liftToSyntaxTreeParser()
        val tree = parser.parseToEnd(grammar.tokenizer.tokenize("a"))
        assertEquals("a", tree.item.text)
        assertEquals(grammar, tree.parser)
        assertEquals(0..0, tree.range)
    }
}
