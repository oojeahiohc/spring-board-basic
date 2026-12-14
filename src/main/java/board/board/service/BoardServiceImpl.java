package board.board.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import board.board.dto.BoardDto;
import board.board.mapper.BoardMapper;

@Service // 스프링 MVC의 서비스임을 나타낸다.
public class BoardServiceImpl implements BoardService {
	
	// 데이터베이스에 접근하는 DAO 빈 선언
	@Autowired
	private BoardMapper boardMapper;
	
	// 게시글 목록 조회
	@Override
	public List<BoardDto> selectBoardList() throws Exception {
		// 사용자 요청을 처리하기 위한 비즈니스 로직 구현
		return boardMapper.selectBoardList();
	}
	
	// 게시글 등록
	@Override
	public void insertBoard(BoardDto board) throws Exception {
		boardMapper.insertBoard(board);
	}
	
	// 게시글 상세
	@Override
	public BoardDto selectBoardDetail(int boardIdx) throws Exception {
		// 조회수 증가
		boardMapper.updateHitCount(boardIdx);
		// 게시글 내용 조회
		BoardDto board = boardMapper.selectBoardDetail(boardIdx);
		
		return board;
	}
	
	@Override
	public void updateBoard(BoardDto board) throws Exception {
		boardMapper.updateBoard(board);
	}
	
	@Override
	public void deleteBoard(int boardIdx) throws Exception {
		boardMapper.deleteBoard(boardIdx);
	}
}
